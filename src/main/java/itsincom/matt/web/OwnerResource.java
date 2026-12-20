package itsincom.matt.web;

import itsincom.matt.persistence.entity.Owner;
import itsincom.matt.service.OwnerService;
import itsincom.matt.web.mapper.OwnerMapper;
import itsincom.matt.web.model.OwnerDTO;
import itsincom.matt.web.model.OwnerListDTO;
import jakarta.annotation.security.DenyAll;
import jakarta.annotation.security.PermitAll;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Path("/owner")
@DenyAll
public class OwnerResource {

    private final OwnerService ownerService;
    private final OwnerMapper ownerMapper;

    public OwnerResource(OwnerService ownerService, OwnerMapper ownerMapper) {
        this.ownerService = ownerService;
        this.ownerMapper = ownerMapper;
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

    // PUT /owner/{id}
}
