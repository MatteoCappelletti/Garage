package itsincom.matt.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import itsincom.matt.persistence.entity.Vehicle;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Map;

@ApplicationScoped
public class VehicleRepository implements PanacheRepositoryBase<Vehicle, Integer> {

    public Vehicle getByOwnerId(int ownerId) {
        String query = "SELECT v FROM Vehicle v WHERE v.owner.id = :ownerId";
        return find(query, Map.of(
                "ownerId", ownerId
        )).firstResult();
    }

}
