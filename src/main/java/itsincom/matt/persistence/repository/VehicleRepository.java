package itsincom.matt.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import itsincom.matt.persistence.entity.Vehicle;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@ApplicationScoped
public class VehicleRepository implements PanacheRepositoryBase<Vehicle, Integer> {

    public List<Vehicle> getByOwnerId(int ownerId) {
        String query = "SELECT v FROM Vehicle v WHERE v.owner.id = :ownerId";
        return find(query, Map.of(
                "ownerId", ownerId
        )).list();
    }

    public Optional<Vehicle> findByPlate(String plate) {
        String query = "SELECT v FROM Vehicle v WHERE v.licensePlate = :plate";
        return find(query, Map.of(
                "plate", plate
        )).singleResultOptional();
    }
}
