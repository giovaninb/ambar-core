package com.ambar.core.patients.api;

import com.ambar.core.patients.application.GetPatientDashboardSummaryUseCase.DashboardSummary;

public record DashboardSummaryResponse(long totalPatients, long recentlyUpdatedPatients) {

    public static DashboardSummaryResponse from(DashboardSummary summary) {
        return new DashboardSummaryResponse(summary.totalPatients(), summary.recentlyUpdatedPatients());
    }
}
