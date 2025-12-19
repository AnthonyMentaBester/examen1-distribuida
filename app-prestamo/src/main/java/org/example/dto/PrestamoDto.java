package org.example.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class PrestamoDto {
    private Integer id;
    private BigDecimal montoTotal;
    private List<PagoDto> pagos;
}