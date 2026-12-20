package itsincom.matt.web.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ResultDTO {

    private boolean ok;

    private String errorMessage;

    private Integer id;
}
