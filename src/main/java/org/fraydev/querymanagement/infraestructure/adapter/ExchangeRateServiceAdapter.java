package org.fraydev.querymanagement.infraestructure.adapter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.fraydev.querymanagement.application.dto.ExchangeRateDto;
import org.fraydev.querymanagement.domain.port.out.ExchangeRateServicePort;
import org.fraydev.querymanagement.infraestructure.client.ExchangeRateServiceClient;

@ApplicationScoped
public class ExchangeRateServiceAdapter implements ExchangeRateServicePort {

    @Inject
    @RestClient
    ExchangeRateServiceClient exchangeRateServiceClient;

    @Override
    public ExchangeRateDto getExchangeRate() {
        return exchangeRateServiceClient.getExchangeRateResource();
    }
}
