package org.acme.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.acme.entities.BankAdmin;

@ApplicationScoped
public class BankAdminRepository implements PanacheRepository<BankAdmin> {
}
