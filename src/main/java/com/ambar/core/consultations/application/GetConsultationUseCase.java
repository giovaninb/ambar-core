package com.ambar.core.consultations.application;

import com.ambar.core.consultations.domain.Consultation;
import com.ambar.core.consultations.domain.ConsultationNotFoundException;
import com.ambar.core.consultations.domain.ConsultationRepository;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetConsultationUseCase {

    private final ConsultationRepository consultations;

    public GetConsultationUseCase(ConsultationRepository consultations) {
        this.consultations = consultations;
    }

    @Transactional(readOnly = true)
    public Consultation execute(UUID id, String ownerAccountId) {
        return consultations.findByIdAndOwnerAccountId(id, ownerAccountId)
                .orElseThrow(() -> new ConsultationNotFoundException(id));
    }
}
