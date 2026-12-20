package itsincom.matt.web.mapper;

import itsincom.matt.service.model.Result;
import itsincom.matt.web.model.ResultDTO;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ResultMapper {

    public ResultDTO toDTO (Result result) {
        ResultDTO resultDTO = new ResultDTO();

        resultDTO.setOk(result.isOk());
        resultDTO.setErrorMessage(result.getErrorMessage());
        resultDTO.setId(result.getId());

        return resultDTO;
    }
}
