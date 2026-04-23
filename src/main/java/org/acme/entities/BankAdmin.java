package org.acme.entities;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "bank_admins")
public class BankAdmin extends PanacheEntity {

    @Column(name = "employee_id", unique = true, nullable = false)
    public String employeeId; // Misal: ADM-001

    @Column(name = "full_name", nullable = false)
    public String fullName;

    @Column(unique = true, nullable = false)
    public String username;

    @Column(name = "password_hash", nullable = false)
    public String passwordHash;

    @Column(unique = true)
    public String email;

    @Enumerated(EnumType.STRING)
    public AdminRole role; // Menggunakan Enum agar pilihan role kaku (aman)

    @Column(name = "created_at")
    public LocalDateTime createdAt = LocalDateTime.now();

    // Helper method untuk mencari admin berdasarkan username
    public static BankAdmin findByUsername(String username) {
        return find("username", username).firstResult();
    }

    enum AdminRole {
        SUPER_ADMIN, TELLER, CUSTOMER_SERVICE
    }
}
