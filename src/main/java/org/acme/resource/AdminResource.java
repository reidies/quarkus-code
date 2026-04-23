package org.acme.resource;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.entities.BankAdmin;
import org.acme.repository.BankAdminRepository;

import java.util.List;

@Path("/admins")
@Produces(MediaType.APPLICATION_JSON)
public class AdminResource {

    @Inject
    BankAdminRepository adminRepository;

    @GET
    public List<BankAdmin> listAll() {
        return adminRepository.listAll();
    }

    @POST
    @Transactional
    public Response register(BankAdmin admin) {
        adminRepository.persist(admin);
        return Response.status(201).build();
    }

}
