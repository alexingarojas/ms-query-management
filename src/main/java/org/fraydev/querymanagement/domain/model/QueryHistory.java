package org.fraydev.querymanagement.domain.model;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class QueryHistory {
    private Long id;
    private String dni;
    private LocalDateTime requestDate;
    private BigDecimal purchase;
    private BigDecimal sale;
    private BigDecimal sunat;
}
