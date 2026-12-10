package itsincom.matt.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import itsincom.matt.persistence.entity.Service;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class ServiceRepository implements PanacheRepositoryBase<Service, Integer> {

    public List<Service> getByVehicleId(int vehicleId) {
        String query = "SELECT s FROM Service s WHERE s.vehicle.id = :vehicleId";
        return find(query, Map.of(
                "vehicleId", vehicleId
        )).list();
    }

    public List<Service> findActiveNow() {
        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
        String query = """
                SELECT s FROM Service s
                WHERE s.arrivalAt <= :now
                AND (s.deliveredAt > :now OR s.deliveredAt IS NULL)
                """;
        return find(query, Map.of(
                "now", now
        )).list();
    }

    public List<Service> findActiveAtDate(OffsetDateTime date) {
        String query = """
                    SELECT s FROM Service s
                    WHERE s.arrivalAt <:date
                    AND (s.deliveredAt >= :date OR s.deliveredAt IS NULL)
                    """;
        return find(query, Map.of(
                "date", date
        )).list();
    }

}
