package com.ambar.core.patients.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Patient {

    private final UUID id;
    private final String displayName;
    private final String ownerAccountId;
    private final Instant createdAt;
    private final Instant updatedAt;

    public Patient(UUID id, String displayName, String ownerAccountId, Instant createdAt, Instant updatedAt) {
        this.id = Objects.requireNonNull(id);
        this.displayName = Objects.requireNonNull(displayName);
        this.ownerAccountId = ownerAccountId;
        this.createdAt = Objects.requireNonNull(createdAt);
        this.updatedAt = Objects.requireNonNull(updatedAt);
    }

    public static Patient createNew(String displayName, String ownerAccountId, Instant now) {
        return new Patient(UUID.randomUUID(), displayName, ownerAccountId, now, now);
    }

    public UUID getId() {
        return id;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getOwnerAccountId() {
        return ownerAccountId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
