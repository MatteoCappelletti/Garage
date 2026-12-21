package itsincom.matt.web.mapper;

import itsincom.matt.persistence.entity.Service;
import itsincom.matt.persistence.entity.Vehicle;
import itsincom.matt.web.model.ServiceDTO;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ServiceMapper {

    public ServiceDTO toDTO(Service service) {
        ServiceDTO serviceDTO = new ServiceDTO();

        serviceDTO.setId(service.getId());
        serviceDTO.setStatus(service.getStatus());
        serviceDTO.setArrivalAt(service.getArrivalAt());
        serviceDTO.setStartedAt(service.getStartedAt());
        serviceDTO.setFinishedAt(service.getFinishedAt());
        serviceDTO.setDeliveredAt(service.getDeliveredAt());

        Vehicle vehicle = service.getVehicle();
        ServiceDTO.VehicleDTO vehicleDTO = new ServiceDTO.VehicleDTO();

        vehicleDTO.setId(vehicle.getId());
        vehicleDTO.setLicensePlate(vehicle.getLicensePlate());
        vehicleDTO.setBrand(vehicle.getBrand());
        vehicleDTO.setModel(vehicle.getModel());

        serviceDTO.setVehicle(vehicleDTO);

        return serviceDTO;
    }
}
