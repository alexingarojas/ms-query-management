package org.fraydev.querymanagement.application.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.fraydev.querymanagement.application.validation.ValidFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class QueryHistoryDto {
    @JsonIgnore
    private Long id;

    @NotNull(message = "El campo 'dni' es obligatorio.")
    @Size(min = 8, max = 8, message = "El campo 'dni' debe tener exactamente 8 dígitos.")
    private String dni;

    private LocalDateTime requestDate;
    private BigDecimal purchase;
    private BigDecimal sale;
    private BigDecimal sunat;

    public String getRequestDateFormatted() {
        if (requestDate == null) return null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return requestDate.format(formatter);
    }
}
