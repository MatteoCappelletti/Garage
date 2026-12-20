package itsincom.matt.web.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class OwnerDTO {

    @Setter
    @Getter
    public static class VehicleDTO {

        private int id;

        private String licensePlate;

        private String brand;

        private String model;
    }

    private int id;

    private String taxCode;

    private String firstName;

    private String lastName;

    private List<VehicleDTO> vehicles;
}
