package com.ambar.core.patients.domain;

import com.ambar.core.shared.exception.NotFoundException;
import java.util.UUID;

public class PatientNotFoundException extends NotFoundException {

    public PatientNotFoundException(UUID id) {
        super("Patient not found: " + id);
    }
}
