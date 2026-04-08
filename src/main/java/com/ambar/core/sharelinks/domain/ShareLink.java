package com.ambar.core.sharelinks.domain;

import java.time.Instant;
import java.util.UUID;

public record ShareLink(
        UUID id,
        String ownerAccountId,
        String token,
        String resourceType,
        String resourceId,
        Instant expiresAt,
        Instant createdAt,
        Instant revokedAt) {

    public static ShareLink createNew(
            String ownerAccountId, String token, String resourceType, String resourceId, Instant expiresAt, Instant now) {
        return new ShareLink(UUID.randomUUID(), ownerAccountId, token, resourceType, resourceId, expiresAt, now, null);
    }

    public ShareLink revoke(Instant now) {
        return new ShareLink(id, ownerAccountId, token, resourceType, resourceId, expiresAt, createdAt, now);
    }

    public ShareLinkStatus statusAt(Instant now) {
        if (revokedAt != null) {
            return ShareLinkStatus.REVOKED;
        }
        if (expiresAt != null && now.isAfter(expiresAt)) {
            return ShareLinkStatus.EXPIRED;
        }
        return ShareLinkStatus.ACTIVE;
    }
}
