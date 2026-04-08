package com.ambar.core.sharelinks.application;

import com.ambar.core.sharelinks.domain.ShareLink;
import com.ambar.core.sharelinks.domain.ShareLinkRepository;
import java.time.Clock;
import java.time.Instant;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateShareLinkUseCase {

    private final ShareLinkRepository repository;
    private final Clock clock;

    public CreateShareLinkUseCase(ShareLinkRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    @Transactional
    public ShareLink execute(String ownerAccountId, String resourceType, String resourceId, Instant expiresAt) {
        if (ownerAccountId == null || ownerAccountId.isBlank()) {
            throw new IllegalArgumentException("ownerAccountId is required");
        }
        if (resourceType == null || resourceType.isBlank()) {
            throw new IllegalArgumentException("resourceType is required");
        }
        if (resourceId == null || resourceId.isBlank()) {
            throw new IllegalArgumentException("resourceId is required");
        }
        Instant now = clock.instant();
        if (expiresAt != null && !expiresAt.isAfter(now)) {
            throw new IllegalArgumentException("expiresAt must be in the future");
        }
        String token = UUID.randomUUID().toString().replace("-", "");
        var link = ShareLink.createNew(ownerAccountId, token, resourceType, resourceId, expiresAt, now);
        return repository.save(link);
    }
}
