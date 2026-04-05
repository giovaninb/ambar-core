package com.ambar.core.records.infrastructure.persistence;

import com.ambar.core.records.domain.RecordType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "records")
public class RecordEntity {

    @Id
    private UUID id;

    @Column(name = "patient_id", nullable = false)
    private UUID patientId;

    @Column(name = "recorded_at", nullable = false)
    private Instant recordedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private RecordType type;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(nullable = false, length = 8000)
    private String content;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected RecordEntity() {}

    public RecordEntity(
            UUID id,
            UUID patientId,
            Instant recordedAt,
            RecordType type,
            String title,
            String content,
            Instant createdAt,
            Instant updatedAt) {
        this.id = id;
        this.patientId = patientId;
        this.recordedAt = recordedAt;
        this.type = type;
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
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
