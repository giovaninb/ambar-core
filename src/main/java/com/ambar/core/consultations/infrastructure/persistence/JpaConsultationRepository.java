package com.ambar.core.consultations.infrastructure.persistence;

import com.ambar.core.consultations.domain.Consultation;
import com.ambar.core.consultations.domain.ConsultationRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public class JpaConsultationRepository implements ConsultationRepository {

    private final ConsultationEntityRepository delegate;

    public JpaConsultationRepository(ConsultationEntityRepository delegate) {
        this.delegate = delegate;
    }

    @Override
    public Consultation save(Consultation consultation) {
        ConsultationEntity entity = ConsultationPersistenceMapper.toNewEntity(consultation);
        return ConsultationPersistenceMapper.toDomain(delegate.save(entity));
    }

    @Override
    public Optional<Consultation> findByIdAndOwnerAccountId(UUID id, String ownerAccountId) {
        return delegate.findByIdAndOwnerAccountId(id, ownerAccountId).map(ConsultationPersistenceMapper::toDomain);
    }

    @Override
    public List<Consultation> findByPatientIdOrderByOccurredOnDesc(UUID patientId) {
        return delegate.findByPatientIdOrderByOccurredOnDesc(patientId).stream()
                .map(ConsultationPersistenceMapper::toDomain)
                .toList();
    }
}
