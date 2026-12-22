
package com.vehicle.management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.vehicle.management.entity.Vehicle;
import com.vehicle.management.repository.VehicleRepository;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Add Vehicle
    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    // Get All Vehicles
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Get Vehicle By ID
    public Optional<Vehicle> getVehicleById(int id) {
        return vehicleRepository.findById(id);
    }

    // Update Vehicle
    public Vehicle updateVehicle(int id, Vehicle vehicle) {
        vehicle.setVehicleId(id);
        return vehicleRepository.save(vehicle);
    }

    // Delete Vehicle
    public void deleteVehicle(int id) {
        vehicleRepository.deleteById(id);
    }
}
