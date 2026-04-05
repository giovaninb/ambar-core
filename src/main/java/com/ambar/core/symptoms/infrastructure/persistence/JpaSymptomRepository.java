package com.ambar.core.symptoms.infrastructure.persistence;

import com.ambar.core.symptoms.domain.SymptomRecord;
import com.ambar.core.symptoms.domain.SymptomRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public class JpaSymptomRepository implements SymptomRepository {

    private final SymptomEntityRepository delegate;

    public JpaSymptomRepository(SymptomEntityRepository delegate) {
        this.delegate = delegate;
    }

    @Override
    public SymptomRecord save(SymptomRecord symptomRecord) {
        return SymptomPersistenceMapper.toDomain(delegate.save(SymptomPersistenceMapper.toEntity(symptomRecord)));
    }

    @Override
    public List<SymptomRecord> findByPatientIdOrderByObservedAtDesc(UUID patientId) {
        return delegate.findByPatientIdOrderByObservedAtDesc(patientId).stream()
                .map(SymptomPersistenceMapper::toDomain)
                .toList();
    }
}
