package com.ambar.core.consultations.api;

import com.ambar.core.consultations.domain.ConsultationStatus;
import com.ambar.core.consultations.domain.VisitType;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;
import java.util.UUID;

public class CreateConsultationRequest {

    @NotNull
    private UUID patientId;

    @NotNull
    private Instant occurredOn;

    private ConsultationStatus status;
    private VisitType visitType;
    private String reason;
    private String instructions;
    private String requestedExams;
    private String nextSteps;
    private String professional;
    private String specialty;

    public UUID getPatientId() {
        return patientId;
    }

    public void setPatientId(UUID patientId) {
        this.patientId = patientId;
    }

    public Instant getOccurredOn() {
        return occurredOn;
    }

    public void setOccurredOn(Instant occurredOn) {
        this.occurredOn = occurredOn;
    }

    public ConsultationStatus getStatus() {
        return status;
    }

    public void setStatus(ConsultationStatus status) {
        this.status = status;
    }

    public VisitType getVisitType() {
        return visitType;
    }

    public void setVisitType(VisitType visitType) {
        this.visitType = visitType;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public String getRequestedExams() {
        return requestedExams;
    }

    public void setRequestedExams(String requestedExams) {
        this.requestedExams = requestedExams;
    }

    public String getNextSteps() {
        return nextSteps;
    }

    public void setNextSteps(String nextSteps) {
        this.nextSteps = nextSteps;
    }

    public String getProfessional() {
        return professional;
    }

    public void setProfessional(String professional) {
        this.professional = professional;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }
}
