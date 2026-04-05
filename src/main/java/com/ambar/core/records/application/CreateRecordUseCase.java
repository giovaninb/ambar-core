package com.ambar.core.records.application;

import com.ambar.core.patients.domain.PatientNotFoundException;
import com.ambar.core.patients.domain.PatientRepository;
import com.ambar.core.records.domain.ClinicalRecord;
import com.ambar.core.records.domain.RecordRepository;
import com.ambar.core.records.domain.RecordType;
import java.time.Clock;
import java.time.Instant;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateRecordUseCase {

    private final RecordRepository records;
    private final PatientRepository patients;
    private final Clock clock;

    public CreateRecordUseCase(RecordRepository records, PatientRepository patients, Clock clock) {
        this.records = records;
        this.patients = patients;
        this.clock = clock;
    }

    @Transactional
    public ClinicalRecord execute(
            String ownerAccountId,
            UUID patientId,
            Instant recordedAt,
            RecordType type,
            String title,
            String content) {
        if (patients.findByIdAndOwnerAccountId(patientId, ownerAccountId).isEmpty()) {
            throw new PatientNotFoundException(patientId);
        }
        ClinicalRecord created =
                ClinicalRecord.createNew(patientId, recordedAt, type, title, content, clock.instant());
        return records.save(created);
    }
}
