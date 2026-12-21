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
public class ServiceUpdateRequest {

    private int vehicleId;

    private String status;

    private OffsetDateTime arrivalAt;

    private OffsetDateTime startedAt;

    private OffsetDateTime finishedAt;

    private OffsetDateTime deliveredAt;
}
