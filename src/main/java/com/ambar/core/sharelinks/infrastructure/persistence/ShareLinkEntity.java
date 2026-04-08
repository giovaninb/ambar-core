package com.ambar.core.sharelinks.infrastructure.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "share_links")
public class ShareLinkEntity {

    @Id
    private UUID id;

    @Column(name = "owner_account_id", nullable = false, length = 64)
    private String ownerAccountId;

    @Column(nullable = false, length = 128, unique = true)
    private String token;

    @Column(name = "resource_type", nullable = false, length = 64)
    private String resourceType;

    @Column(name = "resource_id", nullable = false, length = 128)
    private String resourceId;

    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "revoked_at")
    private Instant revokedAt;

    protected ShareLinkEntity() {}

    public ShareLinkEntity(
            UUID id,
            String ownerAccountId,
            String token,
            String resourceType,
            String resourceId,
            Instant expiresAt,
            Instant createdAt,
            Instant revokedAt) {
        this.id = id;
        this.ownerAccountId = ownerAccountId;
        this.token = token;
        this.resourceType = resourceType;
        this.resourceId = resourceId;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
        this.revokedAt = revokedAt;
    }

    public UUID getId() {
        return id;
    }

    public String getOwnerAccountId() {
        return ownerAccountId;
    }

    public String getToken() {
        return token;
    }

    public String getResourceType() {
        return resourceType;
    }

    public String getResourceId() {
        return resourceId;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getRevokedAt() {
        return revokedAt;
    }
}
