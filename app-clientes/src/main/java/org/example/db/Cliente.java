package org.example.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "clientes")
@Getter
@Setter
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "cedula")
    private String cedula;
    @Column(name = "email")
    private String email;
    @Column(name = "cliente_id")
    private Integer clienteId;
    @OneToMany(mappedBy = "cliente", fetch = FetchType.EAGER)
    private List<Prestamo> prestamos;
}
