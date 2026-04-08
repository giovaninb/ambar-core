package com.ambar.core.exports.infrastructure.persistence;

import com.ambar.core.exports.domain.ExportFormat;
import com.ambar.core.exports.domain.ExportStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "exports")
public class ExportJobEntity {

    @Id
    private UUID id;

    @Column(name = "owner_account_id", nullable = false, length = 64)
    private String ownerAccountId;

    @Column(name = "resource_type", nullable = false, length = 64)
    private String resourceType;

    @Column(name = "resource_id", nullable = false, length = 128)
    private String resourceId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private ExportFormat format;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private ExportStatus status;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(name = "download_path", length = 500)
    private String downloadPath;

    protected ExportJobEntity() {}

    public ExportJobEntity(
            UUID id,
            String ownerAccountId,
            String resourceType,
            String resourceId,
            ExportFormat format,
            ExportStatus status,
            Instant createdAt,
            Instant updatedAt,
            String downloadPath) {
        this.id = id;
        this.ownerAccountId = ownerAccountId;
        this.resourceType = resourceType;
        this.resourceId = resourceId;
        this.format = format;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.downloadPath = downloadPath;
    }

    public UUID getId() {
        return id;
    }

    public String getOwnerAccountId() {
        return ownerAccountId;
    }

    public String getResourceType() {
        return resourceType;
    }

    public String getResourceId() {
        return resourceId;
    }

    public ExportFormat getFormat() {
        return format;
    }

    public ExportStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public String getDownloadPath() {
        return downloadPath;
    }
}
