package org.acme.resource;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.entities.Account;
import org.acme.repository.AccountRepository;
import org.acme.repository.CustomerRepository;
import org.acme.service.BankService;

import java.math.BigDecimal;

@Path("/accounts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AccountResource {
    @Inject
    AccountRepository accountRepository;
    @Inject
    CustomerRepository customerRepository;

    @Inject
    BankService bankService;

    @POST
    @Transactional
    public Response openAccount(Account account) {
        // Pastikan customer ada sebelum buat rekening
        if (account.customer == null || account.customer.id == null) {
            return Response.status(400).entity("Customer ID wajib diisi").build();
        }
        accountRepository.persist(account);
        return Response.status(201).entity(account).build();
    }

    @GET
    @Path("/number/{accNumber}")
    public Account getAccount(@PathParam("accNumber") String accNumber) {
        return accountRepository.findByAccountNumber(accNumber);
    }

    @GET
    @Path("/balance/{accNumber}")
    @RolesAllowed("customer")
    public Response getBalance(@PathParam("accNumber") String accNumber) {
        BigDecimal balance = bankService.getCachedBalance(accNumber);
        return Response.ok(balance).build();
    }
}
