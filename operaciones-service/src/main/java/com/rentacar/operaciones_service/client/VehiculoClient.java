package com.rentacar.operaciones_service.client;

import com.rentacar.operaciones_service.dto.VehiculoResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "vehiculos-service")
public interface VehiculoClient {

    @GetMapping("/api/vehiculos/{id}")
    VehiculoResponse buscarPorId(@PathVariable("id") Long id);

    @PutMapping("/api/vehiculos/{id}/estado")
    VehiculoResponse cambiarEstado(
            @PathVariable("id") Long id,
            @RequestParam("estado") String estado
    );
}