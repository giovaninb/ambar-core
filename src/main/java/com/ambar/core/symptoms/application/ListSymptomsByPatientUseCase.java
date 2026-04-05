package com.ambar.core.symptoms.application;

import com.ambar.core.patients.domain.PatientNotFoundException;
import com.ambar.core.patients.domain.PatientRepository;
import com.ambar.core.symptoms.domain.SymptomRecord;
import com.ambar.core.symptoms.domain.SymptomRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ListSymptomsByPatientUseCase {

    private final SymptomRepository symptoms;
    private final PatientRepository patients;

    public ListSymptomsByPatientUseCase(SymptomRepository symptoms, PatientRepository patients) {
        this.symptoms = symptoms;
        this.patients = patients;
    }

    @Transactional(readOnly = true)
    public List<SymptomRecord> execute(String ownerAccountId, UUID patientId) {
        if (patients.findByIdAndOwnerAccountId(patientId, ownerAccountId).isEmpty()) {
            throw new PatientNotFoundException(patientId);
        }
        return symptoms.findByPatientIdOrderByObservedAtDesc(patientId);
    }
}
