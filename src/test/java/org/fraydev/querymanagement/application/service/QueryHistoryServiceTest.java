package org.fraydev.querymanagement.application.service;

import org.fraydev.querymanagement.application.dto.ExchangeRateDto;
import org.fraydev.querymanagement.application.dto.QueryHistoryDto;
import org.fraydev.querymanagement.domain.model.QueryHistory;
import org.fraydev.querymanagement.domain.port.out.ExchangeRateServicePort;
import org.fraydev.querymanagement.domain.port.out.QueryHistoryRepository;
import org.fraydev.querymanagement.infraestructure.handler.DailyLimitExceededException;
import org.fraydev.querymanagement.infraestructure.handler.NoDataFoundException;
import org.fraydev.querymanagement.shared.QueryHistoryDtoMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class QueryHistoryServiceTest {
    private QueryHistoryRepository repo;
    private QueryHistoryDtoMapper mapper;
    private ExchangeRateServicePort exchangeRateServicePort;
    private QueryHistoryService service;

    @BeforeEach
    void setUp() {
        repo = Mockito.mock(QueryHistoryRepository.class);
        mapper = Mockito.mock(QueryHistoryDtoMapper.class);
        exchangeRateServicePort = Mockito.mock(ExchangeRateServicePort.class);
        service = new QueryHistoryService();
        service.queryHistoryRepository = repo;
        service.queryHistoryMapper = mapper;
        service.exchangeRateServicePort = exchangeRateServicePort;
    }

    @Test
    void testSaveExchangeRateInquiry() {
        QueryHistoryDto dto = new QueryHistoryDto();
        QueryHistory domain = new QueryHistory();
        QueryHistory saved = new QueryHistory();

        Mockito.when(mapper.toDomain(dto)).thenReturn(domain);
        Mockito.when(repo.saveQueryHistory(domain)).thenReturn(saved);
        Mockito.when(mapper.toDto(saved)).thenReturn(dto);

        QueryHistoryDto result = service.saveExchangeRateInquiry(dto);
        assertEquals(dto, result);
    }

    @Test
    void testInquireExchangeRate_DailyLimitExceeded() {
        Mockito.when(repo.countByDniAndDate("12345678", LocalDate.now())).thenReturn(10);

        assertThrows(DailyLimitExceededException.class, () -> {
            service.inquireExchangeRate("12345678");
        });
    }

    @Test
    void testInquireExchangeRate_Success() {
        Mockito.when(mapper.toDomain(Mockito.any())).thenReturn(new QueryHistory());
        ExchangeRateDto exchangeRateDto = new ExchangeRateDto();
        exchangeRateDto.setSunat(BigDecimal.valueOf(3.1));
        exchangeRateDto.setVenta(BigDecimal.valueOf(3.1));
        exchangeRateDto.setCompra(BigDecimal.valueOf(3.1));

        Mockito.when(exchangeRateServicePort.getExchangeRate()).thenReturn(exchangeRateDto);
        Mockito.when(mapper.toDto(Mockito.any())).thenReturn(new QueryHistoryDto());

        QueryHistoryDto result = service.inquireExchangeRate("12345678");
        assertEquals("12345678", result.getDni());
        assertEquals(BigDecimal.valueOf(3.1), result.getSunat());
    }

    @Test
    void testGetQueryHistoryByDni_NoDataFound() {
        Mockito.when(repo.findAllByDni("12345678")).thenReturn(Collections.emptyList());

        assertThrows(NoDataFoundException.class, () -> {
            service.getQueryHistoryByDni("12345678");
        });
    }

    @Test
    void testGetQueryHistoryByDni_Success() {
        QueryHistory history = new QueryHistory();
        QueryHistoryDto dto = new QueryHistoryDto();
        Mockito.when(repo.findAllByDni("12345678")).thenReturn(List.of(history));
        Mockito.when(mapper.toDto(history)).thenReturn(dto);

        List<QueryHistoryDto> result = service.getQueryHistoryByDni("12345678");
        assertEquals(1, result.size());
        assertEquals(dto, result.get(0));
    }
}