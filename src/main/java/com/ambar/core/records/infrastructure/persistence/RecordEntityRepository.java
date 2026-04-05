package com.ambar.core.records.infrastructure.persistence;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecordEntityRepository extends JpaRepository<RecordEntity, UUID> {

    List<RecordEntity> findByPatientIdOrderByRecordedAtDesc(UUID patientId);
}
