package com.ambar.core.exports.domain;

import java.time.Instant;
import java.util.UUID;

public record ExportJob(
        UUID id,
        String ownerAccountId,
        String resourceType,
        String resourceId,
        ExportFormat format,
        ExportStatus status,
        Instant createdAt,
        Instant updatedAt,
        String downloadPath) {

    public static ExportJob createNew(
            String ownerAccountId, String resourceType, String resourceId, ExportFormat format, Instant now) {
        return new ExportJob(
                UUID.randomUUID(),
                ownerAccountId,
                resourceType,
                resourceId,
                format,
                ExportStatus.PENDING,
                now,
                now,
                null);
    }

    public ExportJob markCompleted(Instant now, String downloadPath) {
        return new ExportJob(
                id, ownerAccountId, resourceType, resourceId, format, ExportStatus.COMPLETED, createdAt, now, downloadPath);
    }
}
