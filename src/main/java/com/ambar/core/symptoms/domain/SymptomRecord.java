package com.ambar.core.symptoms.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class SymptomRecord {

    private final UUID id;
    private final UUID patientId;
    private final Instant observedAt;
    private final String name;
    private final Integer severity;
    private final String notes;
    private final Instant createdAt;
    private final Instant updatedAt;

    public SymptomRecord(
            UUID id,
            UUID patientId,
            Instant observedAt,
            String name,
            Integer severity,
            String notes,
            Instant createdAt,
            Instant updatedAt) {
        this.id = Objects.requireNonNull(id);
        this.patientId = Objects.requireNonNull(patientId);
        this.observedAt = Objects.requireNonNull(observedAt);
        this.name = Objects.requireNonNull(name);
        this.severity = severity;
        this.notes = notes != null ? notes : "";
        this.createdAt = Objects.requireNonNull(createdAt);
        this.updatedAt = Objects.requireNonNull(updatedAt);
    }

    public static SymptomRecord createNew(
            UUID patientId, Instant observedAt, String name, Integer severity, String notes, Instant now) {
        return new SymptomRecord(UUID.randomUUID(), patientId, observedAt, name, severity, notes, now, now);
    }

    public UUID getId() { return id; }
    public UUID getPatientId() { return patientId; }
    public Instant getObservedAt() { return observedAt; }
    public String getName() { return name; }
    public Integer getSeverity() { return severity; }
    public String getNotes() { return notes; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
