package org.example.dto;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.List;

@Getter @Setter
public class ClienteReporteDto {
    private String cedula;
    private BigDecimal montoTotalAcumulado;
    private List<PrestamoDto> prestamos;
}
