package com.ambar.core.consultations.infrastructure.persistence;

import com.ambar.core.consultations.domain.ConsultationStatus;
import com.ambar.core.consultations.domain.VisitType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "consultations")
public class ConsultationEntity {

    @Id
    private UUID id;

    @Column(name = "patient_id", nullable = false)
    private UUID patientId;

    @Column(name = "occurred_on", nullable = false)
    private Instant occurredOn;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private ConsultationStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "visit_type", length = 32)
    private VisitType visitType;

    @Column(length = 4000)
    private String reason;

    @Column(length = 8000)
    private String instructions;

    @Column(name = "requested_exams", length = 8000)
    private String requestedExams;

    @Column(name = "next_steps", length = 8000)
    private String nextSteps;

    @Column(length = 500)
    private String professional;

    @Column(length = 500)
    private String specialty;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected ConsultationEntity() {}

    public ConsultationEntity(
            UUID id,
            UUID patientId,
            Instant occurredOn,
            ConsultationStatus status,
            VisitType visitType,
            String reason,
            String instructions,
            String requestedExams,
            String nextSteps,
            String professional,
            String specialty,
            Instant createdAt,
            Instant updatedAt) {
        this.id = id;
        this.patientId = patientId;
        this.occurredOn = occurredOn;
        this.status = status;
        this.visitType = visitType;
        this.reason = reason;
        this.instructions = instructions;
        this.requestedExams = requestedExams;
        this.nextSteps = nextSteps;
        this.professional = professional;
        this.specialty = specialty;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public UUID getPatientId() {
        return patientId;
    }

    public Instant getOccurredOn() {
        return occurredOn;
    }

    public ConsultationStatus getStatus() {
        return status;
    }

    public VisitType getVisitType() {
        return visitType;
    }

    public String getReason() {
        return reason;
    }

    public String getInstructions() {
        return instructions;
    }

    public String getRequestedExams() {
        return requestedExams;
    }

    public String getNextSteps() {
        return nextSteps;
    }

    public String getProfessional() {
        return professional;
    }

    public String getSpecialty() {
        return specialty;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
