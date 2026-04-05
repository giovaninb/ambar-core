package com.ambar.core.records.domain;

import java.util.List;
import java.util.UUID;

public interface RecordRepository {

    ClinicalRecord save(ClinicalRecord record);

    List<ClinicalRecord> findByPatientIdOrderByRecordedAtDesc(UUID patientId);
}
