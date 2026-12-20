package itsincom.matt.service;

import itsincom.matt.persistence.entity.Owner;
import itsincom.matt.persistence.repository.OwnerRepository;
import itsincom.matt.service.model.Result;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class OwnerService {

    private final OwnerRepository ownerRepository;

    public OwnerService(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    public Optional<Owner> findById(int id) {
        return ownerRepository.findByIdOptional(id);
    }

    public List<Owner> findAll() {
        return ownerRepository.listAll();
    }

    @Transactional
    public Result create(
            String taxCode,
            String firstName,
            String lastName
    ) {
        if (taxCode == null || taxCode.isEmpty()) {
            return Result.error("Invalid tax code");
        }
        if (firstName == null || firstName.isEmpty()) {
            return Result.error("Invalid first name");
        }
        if (lastName == null || lastName.isEmpty()) {
            return Result.error("Invalid last name");
        }

        Optional<Owner> ownerByTaxCode = ownerRepository.findByTaxCode(taxCode);
        if (ownerByTaxCode.isPresent()) {
            return Result.error("Owner tax code already exists");
        }

        Owner owner = new Owner();

        owner.setTaxCode(taxCode);
        owner.setFirstName(firstName);
        owner.setLastName(lastName);

        ownerRepository.persist(owner);

        return Result.successWithId(owner.getId());
    }

    @Transactional
    public Result update(
            int ownerIdToUpdate,
            String taxCode,
            String firstName,
            String lastName
    ) {
        if (taxCode == null || taxCode.isEmpty()) {
            return Result.error("Invalid tax code");
        }
        if (firstName == null || firstName.isEmpty()) {
            return Result.error("Invalid first name");
        }
        if (lastName == null || lastName.isEmpty()) {
            return Result.error("Invalid last name");
        }

        Optional<Owner> ownerByTaxCode = ownerRepository.findByTaxCode(taxCode);
        if (ownerByTaxCode.isPresent() && ownerByTaxCode.get().getId() != ownerIdToUpdate) {
            return Result.error("Owner tax code already exists");
        }

        Optional<Owner> optionalOwner = ownerRepository.findByIdOptional(ownerIdToUpdate);
        if  (optionalOwner.isEmpty()) {
            return Result.error("No owner found");
        }

        Owner owner = optionalOwner.get();

        owner.setTaxCode(taxCode);
        owner.setFirstName(firstName);
        owner.setLastName(lastName);

        return Result.successWithId(owner.getId());
    }
}
