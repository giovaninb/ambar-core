package com.ambar.core.exports.api;

import com.ambar.core.exports.domain.ExportFormat;
import com.ambar.core.exports.domain.ExportJob;
import com.ambar.core.exports.domain.ExportStatus;
import java.time.Instant;
import java.util.UUID;

public record ExportJobResponse(
        UUID id,
        String resourceType,
        String resourceId,
        ExportFormat format,
        ExportStatus status,
        Instant createdAt,
        Instant updatedAt,
        String downloadPath) {

    public static ExportJobResponse from(ExportJob job) {
        return new ExportJobResponse(
                job.id(),
                job.resourceType(),
                job.resourceId(),
                job.format(),
                job.status(),
                job.createdAt(),
                job.updatedAt(),
                job.downloadPath());
    }
}
