package com.ambar.core.consultations.infrastructure.persistence;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ConsultationEntityRepository extends JpaRepository<ConsultationEntity, UUID> {
    List<ConsultationEntity> findByPatientIdOrderByOccurredOnDesc(UUID patientId);

    @Query(
            value =
                    """
                    SELECT c.*
                    FROM consultations c
                    JOIN patients p ON p.id = c.patient_id
                    WHERE c.id = :id AND p.owner_account_id = :ownerAccountId
                    """,
            nativeQuery = true)
    Optional<ConsultationEntity> findByIdAndOwnerAccountId(
            @Param("id") UUID id, @Param("ownerAccountId") String ownerAccountId);
}
