package itsincom.matt.web;

import itsincom.matt.persistence.entity.Service;
import itsincom.matt.service.ExcelExportService;
import itsincom.matt.service.ServiceService;
import itsincom.matt.service.model.Result;
import itsincom.matt.web.mapper.ResultMapper;
import itsincom.matt.web.mapper.ServiceMapper;
import itsincom.matt.web.model.*;
import jakarta.annotation.security.DenyAll;
import jakarta.annotation.security.PermitAll;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Path("/service")
@DenyAll
public class ServiceResource {

    private final ServiceService serviceService;
    private final ExcelExportService excelExportService;
    private final ServiceMapper serviceMapper;
    private final ResultMapper resultMapper;

    public ServiceResource(ServiceService serviceService, ExcelExportService excelExportService, ServiceMapper serviceMapper, ResultMapper resultMapper) {
        this.serviceService = serviceService;
        this.excelExportService = excelExportService;
        this.serviceMapper = serviceMapper;
        this.resultMapper = resultMapper;
    }

    // GET /service
    @GET
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @PermitAll
    public ServiceListDTO getServices() {
        List<ServiceDTO> serviceDTOList = new ArrayList<>();
        List<Service> services = serviceService.findAll();

        for (Service service : services) {
            serviceDTOList.add(serviceMapper.toDTO(service));
        }

        return new ServiceListDTO(serviceDTOList);
    }

    // GET /service/{id}
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @PermitAll
    public ServiceDTO getServiceById(
            @PathParam("id") int id
    ) {
        Optional<Service> optionalService = serviceService.findById(id);
        if (optionalService.isEmpty()) {
            return null;
        }

        return serviceMapper.toDTO(optionalService.get());
    }

    // POST /service
    @POST
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @PermitAll
    public ResultDTO insert(
            ServiceCreateRequest request
    ) {
        Result result = serviceService.create(
                request.getVehicleId(),
                request.getArrivalAt()
        );
        return resultMapper.toDTO(result);
    }

    // PUT /service/{id}
    @PUT
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @PermitAll
    public ResultDTO update(
            @PathParam("id") int serviceId,
            ServiceUpdateRequest request
    ) {
        Result result = serviceService.update(
                serviceId,
                request.getVehicleId(),
                request.getStatus(),
                request.getArrivalAt(),
                request.getStartedAt(),
                request.getFinishedAt(),
                request.getDeliveredAt()
        );
        return resultMapper.toDTO(result);
    }

    // GET /service/active
    @GET
    @Path("/active")
    @Produces(MediaType.APPLICATION_JSON)
    @PermitAll
    public ServiceListDTO getActiveServicesByDate(
            @QueryParam("date") OffsetDateTime date
    ) {
        List<ServiceDTO> serviceDTOList = new ArrayList<>();

        List<Service> services;
        if (date != null) {
            services = serviceService.findActiveAt(date);
        }
        else {
            services = serviceService.findActiveNow();
        }

        for (Service service : services) {
            serviceDTOList.add(serviceMapper.toDTO(service));
        }

        return new ServiceListDTO(serviceDTOList);
    }

    // GET /service/active/export
    @GET
    @Path("/active/export")
    @Produces("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
    @PermitAll
    public Response exportActiveServicesExcel() throws IOException {
        byte[] excelBytes = excelExportService.generateActiveServicesExcel();

        return Response
                .ok(excelBytes)
                .header("Content-Disposition", "attachment; filename=\"garage_services.xlsx\"")
                .build();
    }

    // PUT /service/{id}/progress_status
    @PUT
    @Path("/{id}/progress_status")
    @Produces(MediaType.APPLICATION_JSON)
    @PermitAll
    public ResultDTO updateProgress(
            @PathParam("id") int id,
            @FormParam("statusUpdateAt") OffsetDateTime statusUpdateAt
    ) {
        Result result = serviceService.progressStatus(
                id,
                statusUpdateAt
        );

        return resultMapper.toDTO(result);
    }
}
