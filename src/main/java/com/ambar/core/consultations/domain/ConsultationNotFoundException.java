package com.ambar.core.consultations.domain;

import com.ambar.core.shared.exception.NotFoundException;
import java.util.UUID;

public class ConsultationNotFoundException extends NotFoundException {

    public ConsultationNotFoundException(UUID id) {
        super("Consultation not found: " + id);
    }
}
