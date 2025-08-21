package org.fraydev.querymanagement.domain.port.out;

import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.fraydev.querymanagement.application.dto.ExchangeRateDto;

public interface ExchangeRateServicePort {
    ExchangeRateDto getExchangeRate();
}
