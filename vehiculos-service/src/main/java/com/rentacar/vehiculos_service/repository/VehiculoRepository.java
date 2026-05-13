package com.rentacar.vehiculos_service.repository;

import com.rentacar.vehiculos_service.model.EstadoVehiculo;
import com.rentacar.vehiculos_service.model.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    List<Vehiculo> findByMarcaIgnoreCase(String marca);

    List<Vehiculo> findByModeloIgnoreCase(String modelo);

    List<Vehiculo> findByEstado(EstadoVehiculo estado);
}