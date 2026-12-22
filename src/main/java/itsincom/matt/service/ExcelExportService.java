package itsincom.matt.service;

import itsincom.matt.persistence.entity.Service;
import itsincom.matt.persistence.repository.ServiceRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

@ApplicationScoped
public class ExcelExportService {

    private final ServiceRepository serviceRepository;

    public ExcelExportService(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public byte[] generateServicesExcel(List<Service> services) throws IOException {
        try (
                Workbook workbook = new XSSFWorkbook();
                ByteArrayOutputStream out = new ByteArrayOutputStream()
        ) {
            Sheet sheet = workbook.createSheet("ActiveServices");

            Row headers = sheet.createRow(0);
            headers.createCell(0).setCellValue("Service ID");
            headers.createCell(1).setCellValue("Vehicle License Plate");
            headers.createCell(2).setCellValue("Vehicle Brand");
            headers.createCell(3).setCellValue("Vehicle Model");
            headers.createCell(4).setCellValue("Service Status");
            headers.createCell(5).setCellValue("Arrival Date");
            headers.createCell(6).setCellValue("Starting Date");
            headers.createCell(7).setCellValue("Finishing Date");
            headers.createCell(8).setCellValue("Delivery Date");

            int rowNum = 1;
            for (Service service : services) {
                Row row = sheet.createRow(rowNum++);

                row.createCell(0).setCellValue(service.getId());
                row.createCell(1).setCellValue(service.getVehicle().getLicensePlate());
                row.createCell(2).setCellValue(service.getVehicle().getBrand());
                row.createCell(3).setCellValue(service.getVehicle().getModel());
                row.createCell(4).setCellValue(service.getStatus());

                String arrivalDateString = (service.getArrivalAt() != null) ? service.getArrivalAt().toString() : "";
                row.createCell(5).setCellValue(arrivalDateString);

                String startedDateString = (service.getStartedAt() != null) ? service.getStartedAt().toString() : "";
                row.createCell(6).setCellValue(startedDateString);

                String finishedDateString = (service.getFinishedAt() != null) ? service.getFinishedAt().toString() : "";
                row.createCell(7).setCellValue(finishedDateString);

                String deliveredDateString = (service.getDeliveredAt() != null) ? service.getDeliveredAt().toString() : "";
                row.createCell(8).setCellValue(deliveredDateString);
            }

            for (int i = 0; i < 9; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
            return out.toByteArray();
        }
    }

    public byte[] generateActiveServicesExcel() throws IOException {
        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
        List<Service> services = serviceRepository.findActiveAt(now);

        return generateServicesExcel(services);
    }
}
