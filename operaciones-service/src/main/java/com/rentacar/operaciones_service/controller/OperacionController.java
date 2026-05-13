package com.rentacar.operaciones_service.controller;

import com.rentacar.operaciones_service.dto.SolicitudAlquilerRequest;
import com.rentacar.operaciones_service.dto.SolicitudAlquilerResponse;
import com.rentacar.operaciones_service.service.OperacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/operaciones")
@RequiredArgsConstructor
public class OperacionController {

    private final OperacionService service;

    @PostMapping("/alquileres")
    public SolicitudAlquilerResponse registrarAlquiler(@RequestBody SolicitudAlquilerRequest request) {
        return service.registrarSolicitud(request);
    }

    @PostMapping("/alquileres/{vehiculoId}/cancelar")
    public SolicitudAlquilerResponse cancelarAlquiler(@PathVariable Long vehiculoId) {
        return service.cancelarSolicitud(vehiculoId);
    }
}