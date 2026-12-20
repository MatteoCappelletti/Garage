package itsincom.matt.web.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class VehicleCreateRequest {

    private int ownerId;

    private String licensePlate;

    private String brand;

    private String model;
}
