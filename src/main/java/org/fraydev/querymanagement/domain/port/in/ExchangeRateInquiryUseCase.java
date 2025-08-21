package org.fraydev.querymanagement.domain.port.in;
import org.fraydev.querymanagement.application.dto.QueryHistoryDto;

import java.util.List;

public interface ExchangeRateInquiryUseCase {
    QueryHistoryDto inquireExchangeRate(String dni);
    QueryHistoryDto saveExchangeRateInquiry(QueryHistoryDto requestDto);
    List<QueryHistoryDto> getQueryHistoryByDni(String dni);
}
