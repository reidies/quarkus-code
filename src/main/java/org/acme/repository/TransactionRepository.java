package org.acme.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.acme.entities.Account;
import org.acme.entities.Transaction;

import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
public class TransactionRepository implements PanacheRepository<Transaction> {

    // Cari riwayat berdasarkan akun
    public List<Transaction> findByAccount(Account account) {
        return list("account", account);
    }

    // Cari transaksi dalam rentang waktu tertentu
    public List<Transaction> findByPeriod(Account account, LocalDateTime start, LocalDateTime end) {
        return list("account = ?1 and transactionDate between ?2 and ?3", account, start, end);
    }
}
