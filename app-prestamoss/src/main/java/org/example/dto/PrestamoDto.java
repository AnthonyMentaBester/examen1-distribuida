package org.example.dto;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.List;

@Getter @Setter
public class PrestamoDto {
    private Integer id;
    private BigDecimal montoTotal;
    private List<PagoDto> pagos;
}

@Getter @Setter
public class PagoDto {
    private BigDecimal montoPago;
}

@Getter @Setter
public class ClienteReporteDto {
    private String cedula;
    private BigDecimal montoTotalAcumulado;
    private List<PrestamoDto> prestamos;
}

package com.programacion.distribuida.clientes.clients;
import com.programacion.distribuida.clientes.dto.PrestamoDto;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import jakarta.ws.rs.*;
        import List;

@Path("/prestamos")
@RegisterRestClient(baseUri = "stork://prestamos-api")
public interface PrestamoClient {
    @GET
    @Path("/cliente/{clienteId}")
    List<PrestamoDto> getPrestamosByCliente(@PathParam("clienteId") Integer clienteId);
}