package com.ambar.core.symptoms.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;

public class CreateSymptomRequest {

    @NotNull
    private Instant observedAt;

    @NotBlank
    private String name;

    private Integer severity;
    private String notes;

    public Instant getObservedAt() { return observedAt; }
    public void setObservedAt(Instant observedAt) { this.observedAt = observedAt; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getSeverity() { return severity; }
    public void setSeverity(Integer severity) { this.severity = severity; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
