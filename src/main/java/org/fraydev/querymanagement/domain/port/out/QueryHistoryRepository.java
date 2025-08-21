package org.fraydev.querymanagement.domain.port.out;

import org.fraydev.querymanagement.domain.model.QueryHistory;

import java.time.LocalDate;
import java.util.List;

public interface QueryHistoryRepository {
    QueryHistory saveQueryHistory(QueryHistory queryHistory);
    int countByDniAndDate(String dni, LocalDate date);
    List<QueryHistory> findAllByDni(String dni);
}
