package com.ambar.core.symptoms.application;

import com.ambar.core.patients.domain.PatientNotFoundException;
import com.ambar.core.patients.domain.PatientRepository;
import com.ambar.core.symptoms.domain.SymptomRecord;
import com.ambar.core.symptoms.domain.SymptomRepository;
import java.time.Clock;
import java.time.Instant;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateSymptomUseCase {

    private final SymptomRepository symptoms;
    private final PatientRepository patients;
    private final Clock clock;

    public CreateSymptomUseCase(SymptomRepository symptoms, PatientRepository patients, Clock clock) {
        this.symptoms = symptoms;
        this.patients = patients;
        this.clock = clock;
    }

    @Transactional
    public SymptomRecord execute(
            String ownerAccountId, UUID patientId, Instant observedAt, String name, Integer severity, String notes) {
        if (patients.findByIdAndOwnerAccountId(patientId, ownerAccountId).isEmpty()) {
            throw new PatientNotFoundException(patientId);
        }
        SymptomRecord created =
                SymptomRecord.createNew(patientId, observedAt, name, severity, notes, clock.instant());
        return symptoms.save(created);
    }
}
