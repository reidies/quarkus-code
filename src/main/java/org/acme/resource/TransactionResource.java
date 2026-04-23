package org.acme.resource;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.service.BankService;
import org.acme.util.RedisService;

import java.math.BigDecimal;

@Path("/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionResource {

    @Inject
    BankService bankService;
    @POST
    @Path("/transfer")
    public Response transfer(@QueryParam("from") String from,
                             @QueryParam("to") String to,
                             @QueryParam("amount") BigDecimal amount) {

        try {
            bankService.processTransfer(from, to, amount);
            redisService.evictBalance(from);
            redisService.evictBalance(to);
            return Response.ok("Transfer berhasil diproses").build();
        } catch (NotFoundException e) {
            return Response.status(404).entity(e.getMessage()).build();
        } catch (BadRequestException e) {
            return Response.status(400).entity(e.getMessage()).build();
        }
    }

    @Inject
    RedisService redisService;

    @POST
    @Path("/deposit")
    public Response deposit(@QueryParam("account") String acc, @QueryParam("amount") BigDecimal amount) {
        bankService.deposit(acc, amount);
        redisService.evictBalance(acc);
        return Response.ok("Setoran berhasil").build();
    }

    @POST
    @Path("/withdraw")
    public Response withdraw(@QueryParam("account") String acc, @QueryParam("amount") BigDecimal amount) {
        bankService.withdraw(acc, amount);
        redisService.evictBalance(acc);
        return Response.ok("Penarikan berhasil").build();
    }
}
