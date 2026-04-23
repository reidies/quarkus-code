package org.acme.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.acme.entities.Customer;

import java.util.Optional;

@ApplicationScoped
public class CustomerRepository implements PanacheRepository<Customer>
{
    // Cari berdasarkan username
    public Optional<Customer> findByUsername(String username) {
        return find("username", username).firstResultOptional();
    }

    // Cari berdasarkan email
    public Customer findByEmail(String email) {
        return find("email", email).firstResult();
    }
}
