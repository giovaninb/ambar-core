package com.ambar.core.records.application;

import com.ambar.core.patients.domain.PatientNotFoundException;
import com.ambar.core.patients.domain.PatientRepository;
import com.ambar.core.records.domain.ClinicalRecord;
import com.ambar.core.records.domain.RecordRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ListRecordsByPatientUseCase {

    private final RecordRepository records;
    private final PatientRepository patients;

    public ListRecordsByPatientUseCase(RecordRepository records, PatientRepository patients) {
        this.records = records;
        this.patients = patients;
    }

    @Transactional(readOnly = true)
    public List<ClinicalRecord> execute(String ownerAccountId, UUID patientId) {
        if (patients.findByIdAndOwnerAccountId(patientId, ownerAccountId).isEmpty()) {
            throw new PatientNotFoundException(patientId);
        }
        return records.findByPatientIdOrderByRecordedAtDesc(patientId);
    }
}
