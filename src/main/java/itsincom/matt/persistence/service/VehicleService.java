package itsincom.matt.persistence.service;

import itsincom.matt.persistence.entity.Vehicle;
import itsincom.matt.persistence.repository.VehicleRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> findAll() {
        return vehicleRepository.listAll();
    }

    public Vehicle getById(int id) {
        return vehicleRepository.findById(id);
    }

    public List<Vehicle> getByOwnerId(int ownerId) {
        return vehicleRepository.getByOwnerId(ownerId);
    }

    public Vehicle getByPlate(String plate) {
        return vehicleRepository.getByPlate(plate);
    }
}
