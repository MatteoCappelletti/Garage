package itsincom.matt.service;

import itsincom.matt.persistence.entity.Owner;
import itsincom.matt.persistence.entity.Vehicle;
import itsincom.matt.persistence.repository.OwnerRepository;
import itsincom.matt.persistence.repository.VehicleRepository;
import itsincom.matt.service.model.Result;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    private final OwnerRepository ownerRepository;

    public VehicleService(VehicleRepository vehicleRepository, OwnerRepository ownerRepository) {
        this.vehicleRepository = vehicleRepository;
        this.ownerRepository = ownerRepository;
    }

    public List<Vehicle> findAll() {
        return vehicleRepository.listAll();
    }

    public Optional<Vehicle> findById(int id) {
        return vehicleRepository.findByIdOptional(id);
    }

    @Transactional
    public Result create(
            int ownerId,
            String licensePlate,
            String brand,
            String model
    ) {
        if (licensePlate == null || licensePlate.isEmpty()) {
            return Result.error("Invalid license plate");
        }
        if (brand == null || brand.isEmpty()) {
            return Result.error("Invalid brand");
        }
        if (model == null || model.isEmpty()) {
            return Result.error("Invalid model");
        }

        Optional<Vehicle> optionalVehicleByPlate = vehicleRepository.findByPlate(licensePlate);
        if (optionalVehicleByPlate.isPresent()) {
            return Result.error("Vehicle by this plate already exists");
        }

        Optional<Owner> optionalOwner = ownerRepository.findByIdOptional(ownerId);

        if (optionalOwner.isEmpty()) {
            return Result.error("Owner not found");
        }

        Owner owner = optionalOwner.get();

        Vehicle vehicle = new Vehicle();

        vehicle.setOwner(owner);
        vehicle.setLicensePlate(licensePlate);
        vehicle.setBrand(brand);
        vehicle.setModel(model);

        vehicleRepository.persist(vehicle);

        return Result.successWithId(vehicle.getId());
    }

    @Transactional
    public Result update(
            int vehicleIdToUpdate,
            int ownerId,
            String licensePlate,
            String brand,
            String model
    ) {
        if (licensePlate == null || licensePlate.isEmpty()) {
            return Result.error("Invalid license plate");
        }
        if (brand == null || brand.isEmpty()) {
            return Result.error("Invalid brand");
        }
        if (model == null || model.isEmpty()) {
            return Result.error("Invalid model");
        }

        Optional<Vehicle> vehicleByPlate = vehicleRepository.findByPlate(licensePlate);
        if (vehicleByPlate.isPresent() && vehicleByPlate.get().getId() != vehicleIdToUpdate) {
            return Result.error("Vehicle by this plate already exists");
        }

        Optional<Vehicle> optionalVehicle = vehicleRepository.findByIdOptional(vehicleIdToUpdate);

        if (optionalVehicle.isEmpty()) {
            return Result.error("Vehicle not found");
        }

        Optional<Owner> optionalOwner = ownerRepository.findByIdOptional(ownerId);

        if (optionalOwner.isEmpty()) {
            return Result.error("Owner not found");
        }

        Vehicle vehicle = optionalVehicle.get();
        Owner owner = optionalOwner.get();

        vehicle.setOwner(owner);
        vehicle.setLicensePlate(licensePlate);
        vehicle.setBrand(brand);
        vehicle.setModel(model);

        return Result.successWithId(vehicle.getId());
    }

    public List<Vehicle> getByOwnerId(int ownerId) {
        return vehicleRepository.getByOwnerId(ownerId);
    }

    public Optional<Vehicle> findByPlate(String plate) {
        return vehicleRepository.findByPlate(plate);
    }
}
