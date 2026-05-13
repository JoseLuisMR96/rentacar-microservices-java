package com.rentacar.operaciones_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SolicitudAlquilerResponse {

    private Long vehiculoId;
    private String cliente;
    private String estadoSolicitud;
    private String mensaje;
}