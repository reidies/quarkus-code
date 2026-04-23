package org.acme.entities;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "customer")
public class Customer extends PanacheEntity {
    @Column(name = "full_name", nullable = false)
    public String fullName;

    @Column(unique = true, nullable = false)
    public String username;

    @Column(name = "password_hash", nullable = false)
    public String passwordHash;

    @Column(unique = true)
    public String email;

    // Relasi 1 ke Banyak: 1 Customer punya banyak Accounts
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    public List<Account> accounts;

    // Helper method untuk mencari nasabah berdasarkan username
    public static Customer findByUsername(String username) {
        return find("username", username).firstResult();
    }
}
