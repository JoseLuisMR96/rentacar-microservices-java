package com.rentacar.operaciones_service.service;

import com.rentacar.operaciones_service.client.VehiculoClient;
import com.rentacar.operaciones_service.dto.SolicitudAlquilerRequest;
import com.rentacar.operaciones_service.dto.SolicitudAlquilerResponse;
import com.rentacar.operaciones_service.dto.VehiculoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OperacionService {

    private final VehiculoClient vehiculoClient;

    public SolicitudAlquilerResponse registrarSolicitud(SolicitudAlquilerRequest request) {

        VehiculoResponse vehiculo;

        try {
            vehiculo = vehiculoClient.buscarPorId(request.getVehiculoId());
        } catch (Exception e) {
            return SolicitudAlquilerResponse.builder()
                    .vehiculoId(request.getVehiculoId())
                    .cliente(request.getNombreCliente())
                    .estadoSolicitud("ERROR")
                    .mensaje("No fue posible consultar el vehículo en vehiculos-service. Detalle: " + e.getMessage())
                    .build();
        }

        if (vehiculo == null) {
            return SolicitudAlquilerResponse.builder()
                    .vehiculoId(request.getVehiculoId())
                    .cliente(request.getNombreCliente())
                    .estadoSolicitud("ERROR")
                    .mensaje("El microservicio vehículos no devolvió información del vehículo.")
                    .build();
        }

        if (!"DISPONIBLE".equalsIgnoreCase(vehiculo.getEstado())) {
            return SolicitudAlquilerResponse.builder()
                    .vehiculoId(request.getVehiculoId())
                    .cliente(request.getNombreCliente())
                    .estadoSolicitud("RECHAZADA")
                    .mensaje("El vehículo no está disponible para alquiler.")
                    .build();
        }

        try {
            vehiculoClient.cambiarEstado(request.getVehiculoId(), "NO_DISPONIBLE");
        } catch (Exception e) {
            return SolicitudAlquilerResponse.builder()
                    .vehiculoId(request.getVehiculoId())
                    .cliente(request.getNombreCliente())
                    .estadoSolicitud("ERROR")
                    .mensaje("No fue posible actualizar el estado del vehículo. Detalle: " + e.getMessage())
                    .build();
        }

        return SolicitudAlquilerResponse.builder()
                .vehiculoId(request.getVehiculoId())
                .cliente(request.getNombreCliente())
                .estadoSolicitud("CONFIRMADA")
                .mensaje("La solicitud de alquiler fue registrada correctamente.")
                .build();
    }

    public SolicitudAlquilerResponse cancelarSolicitud(Long vehiculoId) {

        try {
            vehiculoClient.cambiarEstado(vehiculoId, "DISPONIBLE");
        } catch (Exception e) {
            return SolicitudAlquilerResponse.builder()
                    .vehiculoId(vehiculoId)
                    .cliente(null)
                    .estadoSolicitud("ERROR")
                    .mensaje("No fue posible cancelar la solicitud. Detalle: " + e.getMessage())
                    .build();
        }

        return SolicitudAlquilerResponse.builder()
                .vehiculoId(vehiculoId)
                .cliente(null)
                .estadoSolicitud("CANCELADA")
                .mensaje("La solicitud fue cancelada y el vehículo quedó disponible nuevamente.")
                .build();
    }
}