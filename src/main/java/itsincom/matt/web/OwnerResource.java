package itsincom.matt.web;

import itsincom.matt.persistence.entity.Owner;
import itsincom.matt.persistence.repository.OwnerRepository;
import itsincom.matt.web.mapper.OwnerMapper;
import itsincom.matt.web.model.OwnerDTO;
import jakarta.annotation.security.DenyAll;
import jakarta.annotation.security.PermitAll;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.Optional;

@Path("/owner")
@DenyAll
public class OwnerResource {

    private final OwnerRepository ownerRepository;
    private final OwnerMapper ownerMapper;

    public OwnerResource(OwnerRepository ownerRepository, OwnerMapper ownerMapper) {
        this.ownerRepository = ownerRepository;
        this.ownerMapper = ownerMapper;
    }

    // GET /owner

    // GET /owner/{id}
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @PermitAll
    public OwnerDTO getOwnerById(
            @PathParam("id") int id
    ) {
        Optional<Owner> optionalOwner = ownerRepository.findByIdOptional(id);
        if (optionalOwner.isEmpty()) {
            return null;
        }

        return ownerMapper.toDTO(optionalOwner.get());
    }

    // POST /owner

    // PUT /owner/{id}
}
