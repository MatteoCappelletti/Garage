package itsincom.matt.web;

import itsincom.matt.persistence.entity.Owner;
import itsincom.matt.service.OwnerService;
import itsincom.matt.service.model.Result;
import itsincom.matt.web.mapper.OwnerMapper;
import itsincom.matt.web.mapper.ResultMapper;
import itsincom.matt.web.model.OwnerCreateRequest;
import itsincom.matt.web.model.OwnerDTO;
import itsincom.matt.web.model.OwnerListDTO;
import itsincom.matt.web.model.ResultDTO;
import jakarta.annotation.security.DenyAll;
import jakarta.annotation.security.PermitAll;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Path("/owner")
@DenyAll
public class OwnerResource {

    private final OwnerService ownerService;
    private final OwnerMapper ownerMapper;
    private final ResultMapper resultMapper;

    public OwnerResource(OwnerService ownerService, OwnerMapper ownerMapper, ResultMapper resultMapper) {
        this.ownerService = ownerService;
        this.ownerMapper = ownerMapper;
        this.resultMapper = resultMapper;
    }

    // GET /owner
    @GET
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @PermitAll
    public OwnerListDTO getOwners() {
        List<OwnerDTO> ownerDTOList = new ArrayList<>();
        List<Owner> owners = ownerService.findAll();

        for (Owner owner : owners) {
            ownerDTOList.add(ownerMapper.toDTO(owner));
        }

        return new OwnerListDTO(ownerDTOList);
    }

    // GET /owner/{id}
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @PermitAll
    public OwnerDTO getOwnerById(
            @PathParam("id") int id
    ) {
        Optional<Owner> optionalOwner = ownerService.findById(id);
        if (optionalOwner.isEmpty()) {
            return null;
        }

        return ownerMapper.toDTO(optionalOwner.get());
    }

    // POST /owner
    @POST
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @PermitAll
    public ResultDTO insert(
            OwnerCreateRequest request
    ) {
        Result result = ownerService.create(
                request.getTaxCode(),
                request.getFirstName(),
                request.getLastName()
        );
        return resultMapper.toDTO(result);
    }

    // PUT /owner/{id}
    @PUT
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @PermitAll
    public ResultDTO update(
            @PathParam("id") int id,
            OwnerCreateRequest request
    ) {
        Result result = ownerService.update(
                id,
                request.getTaxCode(),
                request.getFirstName(),
                request.getLastName()
        );
        return resultMapper.toDTO(result);
    }

}
