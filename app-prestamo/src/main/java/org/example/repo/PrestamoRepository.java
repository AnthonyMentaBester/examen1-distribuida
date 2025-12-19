package org.example.repo;

import org.example.db.*;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class PrestamoRepository implements PanacheRepositoryBase<Prestamo, Integer> {
    public List<Prestamo> findByCliente(Integer clienteId) {
        return list("clienteId", clienteId);
    }
}
