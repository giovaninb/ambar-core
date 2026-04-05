package com.ambar.core.patients.domain;

import java.util.List;

public record PatientPage(List<Patient> items, long total, int page, int size) {}
