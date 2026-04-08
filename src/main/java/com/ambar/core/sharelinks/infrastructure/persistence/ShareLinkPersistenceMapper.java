package com.ambar.core.sharelinks.infrastructure.persistence;

import com.ambar.core.sharelinks.domain.ShareLink;

final class ShareLinkPersistenceMapper {

    private ShareLinkPersistenceMapper() {}

    static ShareLinkEntity toEntity(ShareLink domain) {
        return new ShareLinkEntity(
                domain.id(),
                domain.ownerAccountId(),
                domain.token(),
                domain.resourceType(),
                domain.resourceId(),
                domain.expiresAt(),
                domain.createdAt(),
                domain.revokedAt());
    }

    static ShareLink toDomain(ShareLinkEntity entity) {
        return new ShareLink(
                entity.getId(),
                entity.getOwnerAccountId(),
                entity.getToken(),
                entity.getResourceType(),
                entity.getResourceId(),
                entity.getExpiresAt(),
                entity.getCreatedAt(),
                entity.getRevokedAt());
    }
}
