package itsincom.matt.service;

import itsincom.matt.persistence.entity.Service;
import itsincom.matt.persistence.entity.Vehicle;
import itsincom.matt.persistence.repository.ServiceRepository;
import itsincom.matt.persistence.repository.VehicleRepository;
import itsincom.matt.service.model.Result;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ServiceService {

    private final ServiceRepository serviceRepository;

    private final VehicleRepository vehicleRepository;

    private final List<String> statuses;

    public ServiceService(
            ServiceRepository serviceRepository,
            VehicleRepository vehicleRepository
    ) {
        this.serviceRepository = serviceRepository;
        this.vehicleRepository = vehicleRepository;
        this.statuses = new ArrayList<>(List.of(
                "ARRIVED",
                "ACCEPTED",
                "INSPECTED",
                "IN_PROGRESS",
                "READY",
                "DELIVERED"
        ));
    }

    public List<Service> findAll() { return serviceRepository.listAll(); }

    public Optional<Service> findById(int id) { return serviceRepository.findByIdOptional(id); }

    @Transactional
    public Result create(
            int vehicleId,
            OffsetDateTime arrivalAt
    ) {
        if (arrivalAt == null) {
            return Result.error("Arrival date required");
        }

        Optional<Vehicle> optionalVehicle = vehicleRepository.findByIdOptional(vehicleId);

        if (optionalVehicle.isEmpty()) {
            return Result.error("No vehicle found");
        }

        Vehicle vehicle = optionalVehicle.get();

        Service service = new Service();

        service.setVehicle(vehicle);
        service.setStatus(statuses.getFirst());
        service.setArrivalAt(arrivalAt);
        service.setStartedAt(null);
        service.setFinishedAt(null);
        service.setDeliveredAt(null);

        serviceRepository.persist(service);

        return Result.successWithId(service.getId());
    }

    @Transactional
    public Result update(
            int serviceIdToUpdate,
            int vehicleId,
            String status,
            OffsetDateTime arrivalAt,
            OffsetDateTime startedAt,
            OffsetDateTime finishedAt,
            OffsetDateTime deliveredAt
    ) {
        if (!statuses.contains(status)) {
            return Result.error("Invalid status");
        }
        if (deliveredAt != null) {
            if (finishedAt == null || deliveredAt.isBefore(finishedAt)) {
                return Result.error("Invalid delivery date");
            }
        }
        if (finishedAt != null) {
            if (startedAt == null || finishedAt.isBefore(startedAt)) {
                return Result.error("Invalid finish date");
            }
        }
        if (startedAt != null) {
            if (arrivalAt == null || startedAt.isBefore(arrivalAt)) {
                return Result.error("Invalid start date");
            }
        }
        if (arrivalAt == null) {
            return Result.error("Invalid arrival date");
        }

        Optional<Service> optionalService = serviceRepository.findByIdOptional(serviceIdToUpdate);
        if (optionalService.isEmpty()) {
            return Result.error("No service found");
        }

        Optional<Vehicle> optionalVehicle = vehicleRepository.findByIdOptional(vehicleId);
        if (optionalVehicle.isEmpty()) {
            return Result.error("No vehicle found");
        }

        Service serviceToUpdate = optionalService.get();
        Vehicle vehicle = optionalVehicle.get();

        serviceToUpdate.setVehicle(vehicle);
        serviceToUpdate.setStatus(status);
        serviceToUpdate.setArrivalAt(arrivalAt);
        serviceToUpdate.setStartedAt(startedAt);
        serviceToUpdate.setFinishedAt(finishedAt);
        serviceToUpdate.setDeliveredAt(deliveredAt);

        return Result.successWithId(serviceToUpdate.getId());
    }

    @Transactional
    public Result progressStatus(
            int id,
            OffsetDateTime statusUpdateAt // (should be optional/not always required)
    ) {
        Optional<Service> optionalService = serviceRepository.findByIdOptional(id);

        if (optionalService.isEmpty()) {
            return Result.error("No service found");
        }

        Service serviceToUpdate = optionalService.get();

        String currentStatus = serviceToUpdate.getStatus();
        int currentStatusIndex = statuses.indexOf(currentStatus);

        String nextStatus = null;
        if (
                currentStatusIndex != -1 &&
                currentStatusIndex + 1 < statuses.size()
        ) { nextStatus = statuses.get(currentStatusIndex + 1); }

        switch (nextStatus) {
            // not ARRIVED, only in create(...)
            case "ACCEPTED":
                serviceToUpdate.setStatus(nextStatus);
                break;
            case "INSPECTED":
                serviceToUpdate.setStatus(nextStatus);
                break;
            case "IN_PROGRESS":
                if (serviceToUpdate.getArrivalAt().isAfter(statusUpdateAt)) {
                    return Result.error("Starting date is before arrival date");
                }
                serviceToUpdate.setStatus(nextStatus);
                serviceToUpdate.setStartedAt(statusUpdateAt);
                break;
            case "READY":
                if (serviceToUpdate.getStartedAt().isAfter(statusUpdateAt)) {
                    return Result.error("Finishing date is before starting date");
                }
                serviceToUpdate.setStatus(nextStatus);
                serviceToUpdate.setFinishedAt(statusUpdateAt);
                break;
            case "DELIVERED":
                if (serviceToUpdate.getFinishedAt().isAfter(statusUpdateAt)) {
                    return Result.error("Delivery date is before finishing date");
                }
                serviceToUpdate.setStatus(nextStatus);
                serviceToUpdate.setDeliveredAt(statusUpdateAt);
                break;
            case null:
                return Result.error("Last status already assigned");
            default:
                break;
        }

        return Result.successWithId(serviceToUpdate.getId());
    }

    public List<Service> findByVehicleId(int vehicleId) {
        return serviceRepository.findByVehicleId(vehicleId);
    }

    public List<Service> findActiveNow() {
        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
        return serviceRepository.findActiveAt(now);
    }

    public List<Service> findActiveAt(OffsetDateTime date) {
        if (date == null) {
            return new ArrayList<>();
        }

        return serviceRepository.findActiveAt(date);
    }
}
