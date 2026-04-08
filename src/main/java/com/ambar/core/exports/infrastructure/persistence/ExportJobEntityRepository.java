package com.ambar.core.exports.infrastructure.persistence;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExportJobEntityRepository extends JpaRepository<ExportJobEntity, UUID> {
    Optional<ExportJobEntity> findByIdAndOwnerAccountId(UUID id, String ownerAccountId);
}
