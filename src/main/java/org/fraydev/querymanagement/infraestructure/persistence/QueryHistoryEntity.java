package org.fraydev.querymanagement.infraestructure.persistence;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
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
@Entity
public class QueryHistoryEntity extends PanacheEntity {

    @Column(nullable = false, length = 20)
    private String dni;

    @Column(nullable = true)
    private LocalDateTime requestDate;

    @Column(nullable = true, precision = 10, scale = 4)
    private BigDecimal purchase;

    @Column(nullable = true, precision = 10, scale = 4)
    private BigDecimal sale;

    @Column(nullable = true, precision = 10, scale = 4)
    private BigDecimal sunat;
}
