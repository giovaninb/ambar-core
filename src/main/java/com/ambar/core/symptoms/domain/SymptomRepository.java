package com.ambar.core.symptoms.domain;

import java.util.List;
import java.util.UUID;

public interface SymptomRepository {

    SymptomRecord save(SymptomRecord symptomRecord);

    List<SymptomRecord> findByPatientIdOrderByObservedAtDesc(UUID patientId);
}
