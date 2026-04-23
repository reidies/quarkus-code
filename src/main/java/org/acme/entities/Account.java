package org.acme.entities;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
public class Account extends PanacheEntity {
    @ManyToOne
    @JoinColumn(name = "customer_id")
    public Customer customer;

    @Column(name = "account_number", unique = true, nullable = false)
    public String accountNumber;

    @Column(name = "account_type")
    public String accountType;

    @Column(length = 3, nullable = false)
    public String currency;

    @Column(precision = 15, scale = 2)
    public BigDecimal balance;

    // Helper method untuk mencari berdasarkan nomor rekening
    public static Account findByAccountNumber(String accountNumber) {
        return find("accountNumber", accountNumber).firstResult();
    }
}
