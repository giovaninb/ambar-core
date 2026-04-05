package com.ambar.core.patients.infrastructure.persistence;

import com.ambar.core.patients.domain.Patient;
import com.ambar.core.patients.domain.PatientPage;
import com.ambar.core.patients.domain.PatientRepository;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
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

    @Override
    public PatientPage findPageByOwnerAccountId(
            String ownerAccountId, String query, int page, int size, String sortBy, boolean ascending) {
        String safeSortBy =
                switch (sortBy) {
                    case "displayName" -> "displayName";
                    case "createdAt" -> "createdAt";
                    default -> "updatedAt";
                };
        Sort.Direction direction = ascending ? Sort.Direction.ASC : Sort.Direction.DESC;
        PageRequest pageable = PageRequest.of(page, size, Sort.by(direction, safeSortBy));

        Page<PatientEntity> result =
                (query == null || query.isBlank())
                        ? delegate.findByOwnerAccountId(ownerAccountId, pageable)
                        : delegate.findByOwnerAccountIdAndDisplayNameContainingIgnoreCase(
                                ownerAccountId, query.trim(), pageable);

        return new PatientPage(
                result.getContent().stream().map(PatientPersistenceMapper::toDomain).toList(),
                result.getTotalElements(),
                page,
                size);
    }

    @Override
    public long countByOwnerAccountId(String ownerAccountId) {
        return delegate.countByOwnerAccountId(ownerAccountId);
    }

    @Override
    public long countUpdatedAfter(String ownerAccountId, Instant threshold) {
        return delegate.countByOwnerAccountIdAndUpdatedAtAfter(ownerAccountId, threshold);
    }
}
