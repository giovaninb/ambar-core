package com.ambar.core.patients.infrastructure.persistence;

import com.ambar.core.patients.domain.Patient;
import com.ambar.core.patients.domain.PatientRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public class JpaPatientRepository implements PatientRepository {

    private final PatientEntityRepository delegate;

    public JpaPatientRepository(PatientEntityRepository delegate) {
        this.delegate = delegate;
    }

    @Override
    public Patient save(Patient patient) {
        PatientEntity entity = PatientPersistenceMapper.toNewEntity(patient);
        return PatientPersistenceMapper.toDomain(delegate.save(entity));
    }

    @Override
    public Optional<Patient> findByIdAndOwnerAccountId(UUID id, String ownerAccountId) {
        return delegate.findByIdAndOwnerAccountId(id, ownerAccountId).map(PatientPersistenceMapper::toDomain);
    }

    @Override
    public List<Patient> findAllByOwnerAccountIdOrderByDisplayName(String ownerAccountId) {
        return delegate.findAllByOwnerAccountIdOrderByDisplayNameAsc(ownerAccountId).stream()
                .map(PatientPersistenceMapper::toDomain)
                .toList();
    }
}
