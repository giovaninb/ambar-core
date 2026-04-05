package com.ambar.core.patients.application;

import com.ambar.core.patients.domain.Patient;
import com.ambar.core.patients.domain.PatientNotFoundException;
import com.ambar.core.patients.domain.PatientRepository;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetPatientUseCase {

    private final PatientRepository patients;

    public GetPatientUseCase(PatientRepository patients) {
        this.patients = patients;
    }

    @Transactional
    public Patient execute(UUID id, String ownerAccountId) {
        return patients.findByIdAndOwnerAccountId(id, ownerAccountId)
                .orElseThrow(() -> new PatientNotFoundException(id));
    }
}
