package com.ambar.core.sharelinks.application;

import com.ambar.core.sharelinks.domain.ShareLink;
import com.ambar.core.sharelinks.domain.ShareLinkNotFoundException;
import com.ambar.core.sharelinks.domain.ShareLinkRepository;
import java.time.Clock;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RevokeShareLinkUseCase {

    private final ShareLinkRepository repository;
    private final Clock clock;

    public RevokeShareLinkUseCase(ShareLinkRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    @Transactional
    public ShareLink execute(String ownerAccountId, UUID shareLinkId) {
        var existing = repository
                .findByIdAndOwnerAccountId(shareLinkId, ownerAccountId)
                .orElseThrow(() -> new ShareLinkNotFoundException(shareLinkId));
        var revoked = existing.revoke(clock.instant());
        return repository.save(revoked);
    }
}
