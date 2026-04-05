package com.ambar.core.patients.application;

import com.ambar.core.patients.domain.PatientRepository;
import java.time.Clock;
import java.time.Instant;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetPatientDashboardSummaryUseCase {

    private final PatientRepository patients;
    private final Clock clock;

    public GetPatientDashboardSummaryUseCase(PatientRepository patients, Clock clock) {
        this.patients = patients;
        this.clock = clock;
    }

    @Transactional(readOnly = true)
    public DashboardSummary execute(String ownerAccountId) {
        long total = patients.countByOwnerAccountId(ownerAccountId);
        Instant threshold = clock.instant().minusSeconds(7 * 24 * 60 * 60L);
        long recentlyUpdated = patients.countUpdatedAfter(ownerAccountId, threshold);
        return new DashboardSummary(total, recentlyUpdated);
    }

    public record DashboardSummary(long totalPatients, long recentlyUpdatedPatients) {}
}
