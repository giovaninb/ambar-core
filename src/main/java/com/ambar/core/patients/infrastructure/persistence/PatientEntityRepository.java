package com.ambar.core.patients.infrastructure.persistence;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientEntityRepository extends JpaRepository<PatientEntity, UUID> {
    List<PatientEntity> findAllByOwnerAccountIdOrderByDisplayNameAsc(String ownerAccountId);

    Optional<PatientEntity> findByIdAndOwnerAccountId(UUID id, String ownerAccountId);

    Page<PatientEntity> findByOwnerAccountId(String ownerAccountId, Pageable pageable);

    Page<PatientEntity> findByOwnerAccountIdAndDisplayNameContainingIgnoreCase(
            String ownerAccountId, String displayName, Pageable pageable);

    long countByOwnerAccountId(String ownerAccountId);

    long countByOwnerAccountIdAndUpdatedAtAfter(String ownerAccountId, java.time.Instant threshold);
}
