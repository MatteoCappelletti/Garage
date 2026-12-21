package itsincom.matt.web.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ServiceListDTO {

    private final List<ServiceDTO> serviceDTOList;

    public ServiceListDTO(List<ServiceDTO> serviceDTOList) {
        this.serviceDTOList = serviceDTOList;
    }
}
