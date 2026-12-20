package itsincom.matt.web.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OwnerListDTO {

    private final List<OwnerDTO> ownerDTOList;

    public OwnerListDTO(List<OwnerDTO> ownerDTOList) {
        this.ownerDTOList = ownerDTOList;
    }
}
