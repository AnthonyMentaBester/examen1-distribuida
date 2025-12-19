package org.example.rest;


import org.example.db.*;
import org.example.dto.*;
import org.example.repo.*;
import org.example.clients.*;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import java.math.BigDecimal;

@Path("/clientes")
@ApplicationScoped
public class ClienteRest {
    @Inject
    ClienteRepository repo;
    @Inject
    @RestClient
    PrestamoClient prestamoClient;

    @GET
    @Path("/reporte/{cedula}")
    public Response getReporte(@PathParam("cedula") String cedula) {
        Cliente cliente = repo.find("cedula", cedula).firstResult();
        if(cliente == null) return Response.status(404).build();

        var prestamos = prestamoClient.getPrestamosByCliente(cliente.getId());
        BigDecimal total = prestamos.stream()
                .map(PrestamoDto::getMontoTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        ClienteReporteDto dto = new ClienteReporteDto();
        dto.setCedula(cedula);
        dto.setMontoTotalAcumulado(total);
        dto.setPrestamos(prestamos);

        return Response.ok(dto).build();
    }
}
