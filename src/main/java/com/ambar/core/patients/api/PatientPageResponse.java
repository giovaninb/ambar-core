package com.ambar.core.patients.api;

import java.util.List;

public record PatientPageResponse(List<PatientResponse> items, long total, int page, int size) {}
