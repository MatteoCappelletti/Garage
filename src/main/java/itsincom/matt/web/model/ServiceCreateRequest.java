package itsincom.matt.web.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class ServiceCreateRequest {

    private int vehicleId;

    private OffsetDateTime arrivalAt;
}
