package com.ambar.core.patients.application;

import com.ambar.core.patients.domain.Patient;
import com.ambar.core.patients.domain.PatientRepository;
import java.time.Clock;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreatePatientUseCase {

    private final PatientRepository patients;
    private final Clock clock;

    public CreatePatientUseCase(PatientRepository patients, Clock clock) {
        this.patients = patients;
        this.clock = clock;
    }

    @Transactional
    public Patient execute(String displayName, String ownerAccountId) {
        if (ownerAccountId == null || ownerAccountId.isBlank()) {
            throw new IllegalArgumentException("ownerAccountId is required");
        }
        Patient created = Patient.createNew(displayName, ownerAccountId, clock.instant());
        return patients.save(created);
    }
}
