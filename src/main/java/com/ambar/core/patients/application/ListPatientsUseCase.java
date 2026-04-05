package com.ambar.core.patients.application;

import com.ambar.core.patients.domain.Patient;
import com.ambar.core.patients.domain.PatientPage;
import com.ambar.core.patients.domain.PatientRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ListPatientsUseCase {

    private final PatientRepository patients;

    public ListPatientsUseCase(PatientRepository patients) {
        this.patients = patients;
    }

    @Transactional
    public List<Patient> execute(String ownerAccountId) {
        return patients.findAllByOwnerAccountIdOrderByDisplayName(ownerAccountId);
    }

    @Transactional(readOnly = true)
    public PatientPage executePaged(
            String ownerAccountId, String query, int page, int size, String sortBy, boolean ascending) {
        return patients.findPageByOwnerAccountId(ownerAccountId, query, page, size, sortBy, ascending);
    }
}
