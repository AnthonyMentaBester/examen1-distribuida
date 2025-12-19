package org.example.clients;

import org.example.dto.PrestamoDto;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import jakarta.ws.rs.*;
import java.util.List;

@Path("/prestamos")
@RegisterRestClient(baseUri = "stork://prestamos-api")
public interface PrestamoClient {
    @GET
    @Path("/cliente/{clienteId}")
    List<PrestamoDto> getPrestamosByCliente(@PathParam("clienteId") Integer clienteId);
}