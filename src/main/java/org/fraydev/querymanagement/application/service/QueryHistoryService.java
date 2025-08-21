package org.fraydev.querymanagement.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.fraydev.querymanagement.application.dto.ExchangeRateDto;
import org.fraydev.querymanagement.application.dto.QueryHistoryDto;
import org.fraydev.querymanagement.domain.model.QueryHistory;
import org.fraydev.querymanagement.domain.port.in.ExchangeRateInquiryUseCase;
import org.fraydev.querymanagement.domain.port.out.ExchangeRateServicePort;
import org.fraydev.querymanagement.domain.port.out.QueryHistoryRepository;
import org.fraydev.querymanagement.infraestructure.handler.DailyLimitExceededException;
import org.fraydev.querymanagement.infraestructure.handler.NoDataFoundException;
import org.fraydev.querymanagement.shared.QueryHistoryDtoMapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@ApplicationScoped
public class QueryHistoryService implements ExchangeRateInquiryUseCase {

    @Inject
    QueryHistoryRepository queryHistoryRepository;

    @Inject
    QueryHistoryDtoMapper queryHistoryMapper;

    @Inject
    ExchangeRateServicePort exchangeRateServicePort;

    @Override
    public QueryHistoryDto saveExchangeRateInquiry(QueryHistoryDto requestDto) {
        QueryHistory queryHistory = queryHistoryMapper.toDomain(requestDto);
        QueryHistory savedQueryHistory = queryHistoryRepository.saveQueryHistory(queryHistory);
        return queryHistoryMapper.toDto(savedQueryHistory);
    }

    @Override
    public QueryHistoryDto inquireExchangeRate(String dni) {
        validateDni(dni);

        int consultasHoy = queryHistoryRepository.countByDniAndDate(dni, LocalDate.now());
        if (consultasHoy >= 10) {
            throw new DailyLimitExceededException("El cliente ha superado el límite de 10 consultas por día.");
        }

        ExchangeRateDto response = exchangeRateServicePort.getExchangeRate();
        QueryHistoryDto queryHistoryDto = new QueryHistoryDto();
        queryHistoryDto.setDni(dni);
        queryHistoryDto.setSunat(response.getSunat());
        queryHistoryDto.setSale(response.getVenta());
        queryHistoryDto.setPurchase(response.getCompra());
        queryHistoryDto.setRequestDate(LocalDateTime.now());

        saveExchangeRateInquiry(queryHistoryDto);

        return queryHistoryDto;
    }

    @Override
    public List<QueryHistoryDto> getQueryHistoryByDni(String dni) {
        validateDni(dni);
        Long dniLong = Long.parseLong(dni);
        List<QueryHistory> queryHistory = queryHistoryRepository.findAllByDni(dni);

        if (queryHistory == null || queryHistory.isEmpty()) {
            throw new NoDataFoundException("No se encontró historial de consultas para el DNI proporcionado.");
        }

        return queryHistory.stream()
                .map(queryHistoryMapper::toDto)
                .toList();
    }

    private void validateDni(String dni) {
        if (dni == null || !dni.matches("\\d{8}")) {
            throw new IllegalArgumentException("El DNI debe tener exactamente 8 dígitos numéricos.");
        }
    }
}
