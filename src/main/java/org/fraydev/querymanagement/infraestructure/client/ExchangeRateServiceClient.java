package org.fraydev.querymanagement.infraestructure.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;


import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.fraydev.querymanagement.application.dto.ExchangeRateDto;

@RegisterRestClient(configKey = "org.fraydev.querymanagement.infraestructure.client.ExchangeRateServiceClient")
@Path("/tipo-cambio")
public interface ExchangeRateServiceClient {

    @GET
    @Path("/today.json")
    @Produces(MediaType.APPLICATION_JSON)
    ExchangeRateDto getExchangeRateResource();
}
