package com.rentacar.vehiculos_service.controller;

import com.rentacar.vehiculos_service.model.EstadoVehiculo;
import com.rentacar.vehiculos_service.model.Vehiculo;
import com.rentacar.vehiculos_service.service.VehiculoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
@RequiredArgsConstructor
public class VehiculoController {

    private final VehiculoService service;

    @PostMapping
    public Vehiculo crear(@RequestBody Vehiculo vehiculo) {
        return service.crear(vehiculo);
    }

    @GetMapping
    public List<Vehiculo> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Vehiculo buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Vehiculo actualizar(@PathVariable Long id, @RequestBody Vehiculo vehiculo) {
        return service.actualizar(id, vehiculo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    @GetMapping("/buscar/marca")
    public List<Vehiculo> buscarPorMarca(@RequestParam String marca) {
        return service.buscarPorMarca(marca);
    }

    @GetMapping("/buscar/modelo")
    public List<Vehiculo> buscarPorModelo(@RequestParam String modelo) {
        return service.buscarPorModelo(modelo);
    }

    @GetMapping("/buscar/estado")
    public List<Vehiculo> buscarPorEstado(@RequestParam EstadoVehiculo estado) {
        return service.buscarPorEstado(estado);
    }

   @PutMapping("/{id}/estado")
    public Vehiculo cambiarEstado(@PathVariable Long id, @RequestParam EstadoVehiculo estado) {
        return service.cambiarEstado(id, estado);
    }
}