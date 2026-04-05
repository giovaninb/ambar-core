package com.ambar.core.consultations.application;

import com.ambar.core.consultations.domain.Consultation;
import com.ambar.core.consultations.domain.ConsultationRepository;
import com.ambar.core.patients.domain.PatientNotFoundException;
import com.ambar.core.patients.domain.PatientRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ListConsultationsByPatientUseCase {

    private final ConsultationRepository consultations;
    private final PatientRepository patients;

    public ListConsultationsByPatientUseCase(ConsultationRepository consultations, PatientRepository patients) {
        this.consultations = consultations;
        this.patients = patients;
    }

    @Transactional(readOnly = true)
    public List<Consultation> execute(UUID patientId, String ownerAccountId) {
        if (patients.findByIdAndOwnerAccountId(patientId, ownerAccountId).isEmpty()) {
            throw new PatientNotFoundException(patientId);
        }
        return consultations.findByPatientIdOrderByOccurredOnDesc(patientId);
    }
}
