package itsincom.matt.web.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class VehicleListDTO {

    private final List<VehicleDTO> vehicleDTOList;

    public VehicleListDTO(List<VehicleDTO> vehicleDTOList) {
        this.vehicleDTOList = vehicleDTOList;
    }
}
