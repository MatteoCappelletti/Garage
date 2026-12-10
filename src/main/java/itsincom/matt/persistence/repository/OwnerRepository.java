package itsincom.matt.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import itsincom.matt.persistence.entity.Owner;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class OwnerRepository implements PanacheRepositoryBase<Owner, Integer> {

}
