package itsincom.matt.web.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@ToString
public class OwnerCreateRequest {

    private String taxCode;

    private String firstName;

    private String lastName;
}
