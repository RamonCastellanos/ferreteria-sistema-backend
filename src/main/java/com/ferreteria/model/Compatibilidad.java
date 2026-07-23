package com.ferreteria.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "compatibilidades")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Compatibilidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_producto", nullable = false)
    private Producto producto;

    @Column(name = "tipo_vehiculo", length = 50)
    private String tipoVehiculo;

    @Column(name = "marca_vehiculo", length = 80)
    private String marcaVehiculo;

    @Column(length = 100)
    private String modelo;

    @Column(name = "anio_desde", length = 4)
    private String anioDesde;

    @Column(name = "anio_hasta", length = 4)
    private String anioHasta;

    @Column(length = 50)
    private String motor;
}
