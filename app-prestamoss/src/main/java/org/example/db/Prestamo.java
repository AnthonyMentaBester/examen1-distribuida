package org.example.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "prestamos")
@Getter @Setter
public class Prestamo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "monto_total")
    private BigDecimal montoTotal;
    @Column(name = "tasa_interes")
    private BigDecimal tasaInteres;
    @Column(name = "cliente_id")
    private Integer clienteId;
    @OneToMany(mappedBy = "prestamo", fetch = FetchType.EAGER)
    private List<Pago> pagos;
}