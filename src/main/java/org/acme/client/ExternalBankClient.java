//package org.acme.client;
//
//import io.smallrye.mutiny.Uni;
//import jakarta.ws.rs.POST;
//import jakarta.ws.rs.Path;
//import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
//
//import java.math.BigDecimal;
//
//@RegisterRestClient(config_key = "external-bank-api");
//public interface ExternalBankClient {
//
//    @POST
//    @Path("/receive-transfer")
//    Uni<String> sendMoney(ExternalTransferRequest request);
//
//    class ExternalTransferRequest {
//        public String fromAccount;
//        public String toAccount;
//        public BigDecimal amount;
//
//        public ExternalTransferRequest(String from, String to, BigDecimal amount) {
//            this.fromAccount = from;
//            this.toAccount = to;
//            this.amount = amount;
//        }
//    }
//}
