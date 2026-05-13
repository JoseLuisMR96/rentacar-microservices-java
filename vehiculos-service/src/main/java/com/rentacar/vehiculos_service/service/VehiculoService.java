package com.rentacar.vehiculos_service.service;

import com.rentacar.vehiculos_service.model.EstadoVehiculo;
import com.rentacar.vehiculos_service.model.Vehiculo;
import com.rentacar.vehiculos_service.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculoService {

    private final VehiculoRepository repository;

    public Vehiculo crear(Vehiculo vehiculo) {
        vehiculo.setEstado(EstadoVehiculo.DISPONIBLE);
        return repository.save(vehiculo);
    }

    public List<Vehiculo> listar() {
        return repository.findAll();
    }

    public Vehiculo buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
    }

    public Vehiculo actualizar(Long id, Vehiculo datos) {
        Vehiculo vehiculo = buscarPorId(id);

        vehiculo.setMarca(datos.getMarca());
        vehiculo.setModelo(datos.getModelo());
        vehiculo.setAnio(datos.getAnio());
        vehiculo.setPlaca(datos.getPlaca());
        vehiculo.setColor(datos.getColor());
        vehiculo.setEstado(datos.getEstado());

        return repository.save(vehiculo);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public List<Vehiculo> buscarPorMarca(String marca) {
        return repository.findByMarcaIgnoreCase(marca);
    }

    public List<Vehiculo> buscarPorModelo(String modelo) {
        return repository.findByModeloIgnoreCase(modelo);
    }

    public List<Vehiculo> buscarPorEstado(EstadoVehiculo estado) {
        return repository.findByEstado(estado);
    }

    public Vehiculo cambiarEstado(Long id, EstadoVehiculo estado) {
        Vehiculo vehiculo = buscarPorId(id);
        vehiculo.setEstado(estado);
        return repository.save(vehiculo);
    }
}