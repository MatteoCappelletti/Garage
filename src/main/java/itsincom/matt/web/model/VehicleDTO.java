package itsincom.matt.web.model;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.List;

@Setter
@Getter
public class VehicleDTO {

    @Setter
    @Getter
    public static class OwnerDTO {

        private int id;

        private String taxCode;

        private String firstName;

        private String lastName;
    }

    @Setter
    @Getter
    public static class ServiceDTO {

        private int id;

        private String status;

        private OffsetDateTime arrivalAt;

        private OffsetDateTime startedAt;

        private OffsetDateTime finishedAt;

        private OffsetDateTime deliveredAt;
    }

    private int id;

    private String licensePlate;

    private String brand;

    private String model;

    private OwnerDTO owner;

    private List<ServiceDTO> services;
}
