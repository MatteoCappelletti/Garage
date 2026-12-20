package itsincom.matt.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import itsincom.matt.persistence.entity.Owner;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Map;
import java.util.Optional;

@ApplicationScoped
public class OwnerRepository implements PanacheRepositoryBase<Owner, Integer> {

    public Optional<Owner> findByTaxCode(String taxCode) {
        String query = "SELECT o FROM Owner o WHERE o.taxCode = :taxCode";
        return find(query, Map.of(
                "taxCode", taxCode)
        ).singleResultOptional();
    }
}
