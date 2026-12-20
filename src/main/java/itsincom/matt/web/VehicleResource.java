package itsincom.matt.web;

import itsincom.matt.persistence.entity.Vehicle;
import itsincom.matt.service.VehicleService;
import itsincom.matt.service.model.Result;
import itsincom.matt.web.mapper.ResultMapper;
import itsincom.matt.web.mapper.VehicleMapper;
import itsincom.matt.web.model.ResultDTO;
import itsincom.matt.web.model.VehicleCreateRequest;
import itsincom.matt.web.model.VehicleDTO;
import itsincom.matt.web.model.VehicleListDTO;
import jakarta.annotation.security.DenyAll;
import jakarta.annotation.security.PermitAll;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Path("/vehicle")
@DenyAll
public class VehicleResource {

    private final VehicleService vehicleService;
    private final VehicleMapper vehicleMapper;
    private final ResultMapper resultMapper;

    public VehicleResource(VehicleService vehicleService, VehicleMapper vehicleMapper, ResultMapper resultMapper) {
        this.vehicleService = vehicleService;
        this.vehicleMapper = vehicleMapper;
        this.resultMapper = resultMapper;
    }

    // GET /vehicle
    @GET
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @PermitAll
    public VehicleListDTO getVehicles() {
        List<VehicleDTO> vehicleDTOList = new ArrayList<>();
        List<Vehicle> vehicles = vehicleService.findAll();

        for (Vehicle vehicle : vehicles) {
            vehicleDTOList.add(vehicleMapper.toDTO(vehicle));
        }

        return new VehicleListDTO(vehicleDTOList);
    }

    // GET /vehicle/{id}
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @PermitAll
    public VehicleDTO getVehicleById(
            @PathParam("id") int id
    ) {
        Optional<Vehicle> vehicle = vehicleService.findById(id);
        if (vehicle.isEmpty()) {
            return null;
        }

        return vehicleMapper.toDTO(vehicle.get());
    }

    // POST /vehicle
    @POST
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @PermitAll
    public ResultDTO insert(
            VehicleCreateRequest request
    ) {
        Result result = vehicleService.create(
                request.getOwnerId(),
                request.getLicensePlate(),
                request.getBrand(),
                request.getModel()
        );

        return resultMapper.toDTO(result);
    }

    // PUT /vehicle/{id}
    @PUT
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @PermitAll
    public ResultDTO update(
            @PathParam("id") int id,
            VehicleCreateRequest request
    ) {
        Result result = vehicleService.update(
                id,
                request.getOwnerId(),
                request.getLicensePlate(),
                request.getBrand(),
                request.getModel()
        );

        return resultMapper.toDTO(result);
    }
}
