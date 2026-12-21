package itsincom.matt.web.model;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class ServiceDTO {

    @Getter
    @Setter
    public static class VehicleDTO {

        private int id;

        private String licensePlate;

        private String brand;

        private String model;
    }

    private int id;

    private String status;

    private OffsetDateTime arrivalAt;

    private OffsetDateTime startedAt;

    private OffsetDateTime finishedAt;

    private OffsetDateTime deliveredAt;

    private VehicleDTO vehicle;
}
