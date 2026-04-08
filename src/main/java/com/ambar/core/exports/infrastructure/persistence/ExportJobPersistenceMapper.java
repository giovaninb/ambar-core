package com.ambar.core.exports.infrastructure.persistence;

import com.ambar.core.exports.domain.ExportJob;

final class ExportJobPersistenceMapper {

    private ExportJobPersistenceMapper() {}

    static ExportJobEntity toEntity(ExportJob domain) {
        return new ExportJobEntity(
                domain.id(),
                domain.ownerAccountId(),
                domain.resourceType(),
                domain.resourceId(),
                domain.format(),
                domain.status(),
                domain.createdAt(),
                domain.updatedAt(),
                domain.downloadPath());
    }

    static ExportJob toDomain(ExportJobEntity entity) {
        return new ExportJob(
                entity.getId(),
                entity.getOwnerAccountId(),
                entity.getResourceType(),
                entity.getResourceId(),
                entity.getFormat(),
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                entity.getDownloadPath());
    }
}
