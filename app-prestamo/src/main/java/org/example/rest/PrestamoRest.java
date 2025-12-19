package org.example.rest;


import org.example.db.*;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.example.repo.PrestamoRepository;

import java.util.List;

@Path("/prestamos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PrestamoRest {
    @Inject
    PrestamoRepository repository;

    @GET
    @Path("/cliente/{clienteId}")
    public List<Prestamo> findByCliente(@PathParam("clienteId") Integer clienteId) {
        return repository.findByCliente(clienteId);
    }
}