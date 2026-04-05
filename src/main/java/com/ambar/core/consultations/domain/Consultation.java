package com.ambar.core.consultations.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public final class Consultation {

    private final UUID id;
    private final UUID patientId;
    private final Instant occurredOn;
    private final ConsultationStatus status;
    private final VisitType visitType;
    private final String reason;
    private final String instructions;
    private final String requestedExams;
    private final String nextSteps;
    private final String professional;
    private final String specialty;
    private final Instant createdAt;
    private final Instant updatedAt;

    public Consultation(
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
        this.id = Objects.requireNonNull(id);
        this.patientId = Objects.requireNonNull(patientId);
        this.occurredOn = Objects.requireNonNull(occurredOn);
        this.status = Objects.requireNonNull(status);
        this.visitType = visitType;
        this.reason = reason != null ? reason : "";
        this.instructions = instructions != null ? instructions : "";
        this.requestedExams = requestedExams != null ? requestedExams : "";
        this.nextSteps = nextSteps != null ? nextSteps : "";
        this.professional = professional != null ? professional : "";
        this.specialty = specialty != null ? specialty : "";
        this.createdAt = Objects.requireNonNull(createdAt);
        this.updatedAt = Objects.requireNonNull(updatedAt);
    }

    public static Consultation createNew(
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
            Instant now) {
        return new Consultation(
                UUID.randomUUID(),
                patientId,
                occurredOn,
                status,
                visitType,
                reason,
                instructions,
                requestedExams,
                nextSteps,
                professional,
                specialty,
                now,
                now);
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
