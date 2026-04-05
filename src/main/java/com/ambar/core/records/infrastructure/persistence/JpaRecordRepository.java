package com.ambar.core.records.infrastructure.persistence;

import com.ambar.core.records.domain.ClinicalRecord;
import com.ambar.core.records.domain.RecordRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public class JpaRecordRepository implements RecordRepository {

    private final RecordEntityRepository delegate;

    public JpaRecordRepository(RecordEntityRepository delegate) {
        this.delegate = delegate;
    }

    @Override
    public ClinicalRecord save(ClinicalRecord record) {
        return RecordPersistenceMapper.toDomain(delegate.save(RecordPersistenceMapper.toEntity(record)));
    }

    @Override
    public List<ClinicalRecord> findByPatientIdOrderByRecordedAtDesc(UUID patientId) {
        return delegate.findByPatientIdOrderByRecordedAtDesc(patientId).stream()
                .map(RecordPersistenceMapper::toDomain)
                .toList();
    }
}
