package org.fraydev.querymanagement.infraestructure.adapter.intput;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.ws.rs.core.Response;
import org.fraydev.querymanagement.application.dto.QueryHistoryDto;
import org.fraydev.querymanagement.domain.port.in.ExchangeRateInquiryUseCase;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.when;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
class QueryHistoryResourceTest {
    @InjectMock
    ExchangeRateInquiryUseCase exchangeRateInquiryUseCase;

    @Test
    void testInquireExchangeRate() {
        String dni = "12345678";
        QueryHistoryDto mockDto = new QueryHistoryDto();
        when(exchangeRateInquiryUseCase.inquireExchangeRate(dni)).thenReturn(mockDto);

        QueryHistoryResource resource = new QueryHistoryResource();
        resource.exchangeRateInquiryUseCase = exchangeRateInquiryUseCase;

        Response response = resource.inquireExchangeRate(dni);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertEquals(mockDto, response.getEntity());
    }

    @Test
    void testGetQueryHistoryByDni() {
        String dni = "12345678";
        List<QueryHistoryDto> mockList = Collections.singletonList(new QueryHistoryDto());
        when(exchangeRateInquiryUseCase.getQueryHistoryByDni(dni)).thenReturn(mockList);

        QueryHistoryResource resource = new QueryHistoryResource();
        resource.exchangeRateInquiryUseCase = exchangeRateInquiryUseCase;

        Response response = resource.getQueryHistoryByDni(dni);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertEquals(mockList, response.getEntity());
    }
}