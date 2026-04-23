package org.acme.service;

import io.quarkus.redis.datasource.RedisDataSource;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import org.acme.entities.Account;
import org.acme.entities.Customer;
import org.acme.entities.Transaction;
import org.acme.repository.AccountRepository;
import org.acme.repository.CustomerRepository;
import org.acme.repository.TransactionRepository;

import java.math.BigDecimal;

@ApplicationScoped
public class BankService {

    @Inject
    CustomerRepository customerRepo;
    @Inject
    AccountRepository accountRepo;
    @Inject
    TransactionRepository transactionRepo;

    @Transactional
    public void processTransfer(String fromAcc, String toAcc, BigDecimal amount) {
        Account sender = accountRepo.findByAccountNumber(fromAcc);
        Account receiver = accountRepo.findByAccountNumber(toAcc);

        if (sender == null || receiver == null) throw new NotFoundException("Rekening tidak ditemukan");
        if (sender.balance.compareTo(amount) < 0) throw new BadRequestException("Saldo tidak cukup");

        // Logika Perpindahan Saldo
        sender.balance = sender.balance.subtract(amount);
        receiver.balance = receiver.balance.add(amount);

        // Catat Mutasi Pengirim
        Transaction txOut = new Transaction();
        txOut.account = sender;
        txOut.amount = amount.negate();
        txOut.transactionType = "TRANSFER_OUT";
        txOut.targetAccountNumber = toAcc;
        txOut.currency = "IDR";
        transactionRepo.persist(txOut);

        // Catat Mutasi Penerima
        Transaction txIn = new Transaction();
        txIn.account = receiver;
        txIn.amount = amount;
        txIn.transactionType = "TRANSFER_IN";
        txIn.targetAccountNumber = fromAcc;
        txIn.currency = "IDR";
        transactionRepo.persist(txIn);
    }

    @Transactional
    public void deposit(String accNumber, BigDecimal amount) {
        Account acc = accountRepo.findByAccountNumber(accNumber);
        if (acc == null) throw new NotFoundException("Rekening tidak ditemukan");

        // 1. Update Saldo
        acc.balance = acc.balance.add(amount);

        // 2. Catat Mutasi
        Transaction tx = new Transaction();
        tx.account = acc;
        tx.amount = amount;
        tx.transactionType = "DEPOSIT";
        tx.description = "Setor tunai";
        tx.currency = "IDR";
        transactionRepo.persist(tx);
    }

    @Transactional
    public void withdraw(String accNumber, BigDecimal amount) {
        Account acc = accountRepo.findByAccountNumber(accNumber);
        if (acc == null) throw new NotFoundException("Rekening tidak ditemukan");
        if (acc.balance.compareTo(amount) < 0) throw new BadRequestException("Saldo tidak cukup");

        // 1. Update Saldo
        acc.balance = acc.balance.subtract(amount);

        // 2. Catat Mutasi
        Transaction tx = new Transaction();
        tx.account = acc;
        tx.amount = amount.negate(); // Simpan sebagai minus untuk tarik tunai
        tx.transactionType = "WITHDRAWAL";
        tx.description = "Tarik tunai";
        tx.currency = "IDR";
        transactionRepo.persist(tx);
    }

    @Transactional
    public Customer registerCustomer(Customer customer) {
        customerRepo.persist(customer);
        return customer;
    }

    @Inject
    RedisDataSource redisDataSource;

    public BigDecimal getCachedBalance(String accNumber) {
        var valueCommands = redisDataSource.value(String.class);
        String cached = valueCommands.get("balance:" + accNumber);

        if (cached != null) {
            return new BigDecimal(cached);
        }

        // Jika tidak ada di Redis, ambil dari DB lalu simpan ke Redis selama 5 menit
        Account acc = accountRepo.findByAccountNumber(accNumber);
        valueCommands.setex("balance:" + accNumber, 300, acc.balance.toString());

        return acc.balance;
    }
}
