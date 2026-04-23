//package org.acme.service;
//
//import io.smallrye.mutiny.Uni;
//import jakarta.enterprise.context.ApplicationScoped;
//import jakarta.inject.Inject;
//import jakarta.transaction.Transactional;
//import org.acme.client.ExternalBankClient;
//import org.acme.entities.Account;
//import org.acme.repository.AccountRepository;
//import org.eclipse.microprofile.rest.client.inject.RestClient;
//
//import java.math.BigDecimal;
//
//@ApplicationScoped
//public class InterBankService {
//
//    @Inject
//    AccountRepository accountRepo;
//
//    @Inject
//    @RestClient
//    ExternalBankClient externalBankClient;
//
//    @Transactional
//    public Uni<String> transferToOtherBank(String fromAcc, String targetBankCode, String targetAcc, BigDecimal amount) {
//        Account sender = accountRepo.find("accountNumber", fromAcc).firstResult();
//
//        if (sender == null || sender.balance.compareTo(amount) < 0) {
//            return Uni.createFrom().failure(new RuntimeException("Saldo tidak cukup"));
//        }
//
//        // 1. Potong saldo di bank kita sendiri dulu
//        sender.balance = sender.balance.subtract(amount);
//
//        // 2. Kirim ke API Bank luar secara Async
//        ExternalBankClient.ExternalTransferRequest request = new ExternalBankClient.ExternalTransferRequest(fromAcc, targetAcc, amount);
//
//        return externalBankClient.sendMoney(request)
//                .onItem().transform(response -> "Transfer ke Bank " + targetBankCode + " Sukses: " + response)
//                .onFailure().recoverWithItem(err -> {
//                    // Logika ROLLBACK Manual: Jika API luar gagal, kembalikan saldo nasabah
//                    // (Dalam sistem nyata, ini biasanya pakai pola SAGA atau kompensasi)
//                    sender.balance = sender.balance.add(amount);
//                    return "Gagal kirim ke bank luar: " + err.getMessage();
//                });
//    }
//
//}
