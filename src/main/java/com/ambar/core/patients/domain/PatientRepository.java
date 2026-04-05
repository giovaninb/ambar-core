package com.ambar.core.patients.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PatientRepository {

    Patient save(Patient patient);

    Optional<Patient> findByIdAndOwnerAccountId(UUID id, String ownerAccountId);

    List<Patient> findAllByOwnerAccountIdOrderByDisplayName(String ownerAccountId);
}
