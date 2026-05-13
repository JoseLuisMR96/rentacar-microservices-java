package com.rentacar.operaciones_service.dto;

import lombok.Data;

@Data
public class VehiculoResponse {

    private Long id;
    private String marca;
    private String modelo;
    private Integer anio;
    private String placa;
    private String color;
    private String estado;
}