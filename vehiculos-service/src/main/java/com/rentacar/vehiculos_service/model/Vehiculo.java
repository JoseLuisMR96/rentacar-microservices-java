package com.rentacar.vehiculos_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marca;

    private String modelo;

    private Integer anio;

    private String placa;

    private String color;

    @Enumerated(EnumType.STRING)
    private EstadoVehiculo estado;
}