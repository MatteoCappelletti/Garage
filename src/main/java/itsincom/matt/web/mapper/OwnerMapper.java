package itsincom.matt.web.mapper;

import itsincom.matt.persistence.entity.Owner;
import itsincom.matt.persistence.entity.Vehicle;
import itsincom.matt.web.model.OwnerDTO;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class OwnerMapper {

    public OwnerDTO toDTO(Owner owner) {
        OwnerDTO ownerDTO = new OwnerDTO();

        ownerDTO.setId(owner.getId());
        ownerDTO.setTaxCode(owner.getTaxCode());
        ownerDTO.setFirstName(owner.getFirstName());
        ownerDTO.setLastName(owner.getLastName());

        List<OwnerDTO.VehicleDTO> vehicleDTOs = new ArrayList<>();
        for (Vehicle vehicle : owner.getVehicles()) {
            OwnerDTO.VehicleDTO vehicleDTO = new OwnerDTO.VehicleDTO();

            vehicleDTO.setId(vehicle.getId());
            vehicleDTO.setLicensePlate(vehicle.getLicensePlate());
            vehicleDTO.setBrand(vehicle.getBrand());
            vehicleDTO.setModel(vehicle.getModel());

            vehicleDTOs.add(vehicleDTO);
        }
        ownerDTO.setVehicles(vehicleDTOs);

        return ownerDTO;
    }
}
