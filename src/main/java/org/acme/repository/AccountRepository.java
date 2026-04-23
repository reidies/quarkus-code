package org.acme.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.acme.entities.Account;
import org.acme.entities.Customer;

import java.util.List;

@ApplicationScoped
public class AccountRepository implements PanacheRepository<Account> {

    public Account findByAccountNumber(String accountNumber) {
        return find("accountNumber", accountNumber).firstResult();
    }

    public List<Account> findByCustomer(Customer customer) {
        return list("customer", customer);
    }
}
