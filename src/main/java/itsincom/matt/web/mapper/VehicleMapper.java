package itsincom.matt.web.mapper;

import itsincom.matt.persistence.entity.Owner;
import itsincom.matt.persistence.entity.Service;
import itsincom.matt.persistence.entity.Vehicle;
import itsincom.matt.web.model.VehicleDTO;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class VehicleMapper {

    public VehicleDTO toDTO(Vehicle vehicle) {
        VehicleDTO vehicleDTO = new VehicleDTO();

        vehicleDTO.setId(vehicle.getId());
        vehicleDTO.setLicensePlate(vehicle.getLicensePlate());
        vehicleDTO.setBrand(vehicle.getBrand());
        vehicleDTO.setModel(vehicle.getModel());

        Owner owner = vehicle.getOwner();
        VehicleDTO.OwnerDTO ownerDTO = new VehicleDTO.OwnerDTO();

        ownerDTO.setId(owner.getId());
        ownerDTO.setTaxCode(owner.getTaxCode());
        ownerDTO.setFirstName(owner.getFirstName());
        ownerDTO.setLastName(owner.getLastName());

        vehicleDTO.setOwner(ownerDTO);

        List<VehicleDTO.ServiceDTO> serviceDTOList = new ArrayList<>();
        for (Service service : vehicle.getServices()) {
            VehicleDTO.ServiceDTO serviceDTO = new VehicleDTO.ServiceDTO();

            serviceDTO.setId(service.getId());
            serviceDTO.setStatus(service.getStatus());
            serviceDTO.setArrivalAt(service.getArrivalAt());
            serviceDTO.setStartedAt(service.getStartedAt());
            serviceDTO.setFinishedAt(service.getFinishedAt());
            serviceDTO.setDeliveredAt(service.getDeliveredAt());

            serviceDTOList.add(serviceDTO);
        }
        vehicleDTO.setServices(serviceDTOList);

        return vehicleDTO;
    }
}
