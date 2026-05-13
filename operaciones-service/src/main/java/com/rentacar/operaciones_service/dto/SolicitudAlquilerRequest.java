package com.rentacar.operaciones_service.dto;

import lombok.Data;

@Data
public class SolicitudAlquilerRequest {

    private Long vehiculoId;
    private String nombreCliente;
    private String documentoCliente;
    private String fechaInicio;
    private String fechaFin;
}