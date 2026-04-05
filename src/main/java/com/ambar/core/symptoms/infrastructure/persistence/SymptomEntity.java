package com.ambar.core.symptoms.infrastructure.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "symptoms")
public class SymptomEntity {

    @Id
    private UUID id;

    @Column(name = "patient_id", nullable = false)
    private UUID patientId;

    @Column(name = "observed_at", nullable = false)
    private Instant observedAt;

    @Column(nullable = false, length = 255)
    private String name;

    @Column
    private Integer severity;

    @Column(length = 4000, nullable = false)
    private String notes;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected SymptomEntity() {}

    public SymptomEntity(
            UUID id,
            UUID patientId,
            Instant observedAt,
            String name,
            Integer severity,
            String notes,
            Instant createdAt,
            Instant updatedAt) {
        this.id = id;
        this.patientId = patientId;
        this.observedAt = observedAt;
        this.name = name;
        this.severity = severity;
        this.notes = notes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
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
