package com.ambar.core.records.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class ClinicalRecord {

    private final UUID id;
    private final UUID patientId;
    private final Instant recordedAt;
    private final RecordType type;
    private final String title;
    private final String content;
    private final Instant createdAt;
    private final Instant updatedAt;

    public ClinicalRecord(
            UUID id,
            UUID patientId,
            Instant recordedAt,
            RecordType type,
            String title,
            String content,
            Instant createdAt,
            Instant updatedAt) {
        this.id = Objects.requireNonNull(id);
        this.patientId = Objects.requireNonNull(patientId);
        this.recordedAt = Objects.requireNonNull(recordedAt);
        this.type = Objects.requireNonNull(type);
        this.title = Objects.requireNonNull(title);
        this.content = content != null ? content : "";
        this.createdAt = Objects.requireNonNull(createdAt);
        this.updatedAt = Objects.requireNonNull(updatedAt);
    }

    public static ClinicalRecord createNew(
            UUID patientId, Instant recordedAt, RecordType type, String title, String content, Instant now) {
        return new ClinicalRecord(UUID.randomUUID(), patientId, recordedAt, type, title, content, now, now);
    }

    public UUID getId() { return id; }
    public UUID getPatientId() { return patientId; }
    public Instant getRecordedAt() { return recordedAt; }
    public RecordType getType() { return type; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
