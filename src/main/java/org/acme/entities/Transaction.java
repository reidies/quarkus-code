package org.acme.entities;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "transactions")
public class Transaction extends PanacheEntity {

    @ManyToOne
    @JoinColumn(name = "account_id", nullable = false)
    public Account account; // Rekening pemilik transaksi

    @Column(name = "transaction_type")
    public String transactionType; // 'DEPOSIT', 'WITHDRAWAL', 'TRANSFER'

    @Column(precision = 15, scale = 2)
    public BigDecimal amount;

    public String description;

    @Column(name = "target_account_number")
    public String targetAccountNumber; // Diisi jika tipenya 'TRANSFER'

    @Column(length = 3, nullable = false)
    public String currency;

    @Column(name = "transaction_date")
    public LocalDateTime transactionDate = LocalDateTime.now();

    // Helper untuk mencari riwayat berdasarkan rekening
    public static List<Transaction> findByAccount(Account account) {
        return list("account", account);
    }

}
