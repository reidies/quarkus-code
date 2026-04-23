package org.acme.resource;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.entities.Customer;
import org.acme.repository.CustomerRepository;

import java.util.List;

@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerResource {

    @Inject
    CustomerRepository repository;

    @POST // CREATE
    @Transactional
    public Response create(Customer customer) {
        repository.persist(customer);
        return Response.status(Response.Status.CREATED).entity(customer).build();
    }

    @GET // READ ALL
    public List<Customer> list() {
        return repository.listAll();
    }

    @GET @Path("/{id}") // READ BY ID
    public Customer get(@PathParam("id") Long id) {
        return repository.findByIdOptional(id).orElseThrow(NotFoundException::new);
    }

    @PUT @Path("/{id}") // UPDATE
    @Transactional
    public Customer update(@PathParam("id") Long id, Customer customer) {
        Customer entity = repository.findById(id);
        if(entity == null) throw new NotFoundException();
        entity.fullName = customer.fullName;
        entity.email = customer.email;
        return entity;
    }

    @DELETE @Path("/{id}") // DELETE
    @Transactional
    public void delete(@PathParam("id") Long id) {
        repository.deleteById(id);
    }
}
