package com.example.fleet_management_api.service;

import com.example.fleet_management_api.model.Vehicle;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class VehicleService {

    private final List<Vehicle> vehicles = new ArrayList<>();

    public VehicleService() {
        // Initialize with some mock data
        vehicles.add(new Vehicle(1L, "Truck 1", 34.0522, -118.2437));
        vehicles.add(new Vehicle(2L, "Bus 2", 40.7128, -74.0060));
        vehicles.add(new Vehicle(3L, "Car 3", 51.5074, -0.1278));
    }

    public List<Vehicle> getAllVehicles() {
        // Simulate real-time updates by slightly changing coordinates
        vehicles.forEach(vehicle -> {
            double newLat = vehicle.getLatitude() + ThreadLocalRandom.current().nextDouble(-0.001, 0.001);
            double newLon = vehicle.getLongitude() + ThreadLocalRandom.current().nextDouble(-0.001, 0.001);
            vehicle.setLatitude(newLat);
            vehicle.setLongitude(newLon);
        });
        return vehicles;
    }

    public Optional<Vehicle> getVehicleById(Long id) {
        return vehicles.stream()
                       .filter(vehicle -> vehicle.getId().equals(id))
                       .findFirst();
    }

    public Vehicle addVehicle(Vehicle vehicle) {
        Long newId = vehicles.stream().mapToLong(Vehicle::getId).max().orElse(0L) + 1;
        vehicle.setId(newId);
        vehicles.add(vehicle);
        return vehicle;
    }
}
