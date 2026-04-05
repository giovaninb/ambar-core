package com.ambar.core.patients.infrastructure.persistence;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientEntityRepository extends JpaRepository<PatientEntity, UUID> {
    List<PatientEntity> findAllByOwnerAccountIdOrderByDisplayNameAsc(String ownerAccountId);

    Optional<PatientEntity> findByIdAndOwnerAccountId(UUID id, String ownerAccountId);
}
