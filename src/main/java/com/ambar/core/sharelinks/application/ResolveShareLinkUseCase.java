package com.ambar.core.sharelinks.application;

import com.ambar.core.sharelinks.domain.ShareLink;
import com.ambar.core.sharelinks.domain.ShareLinkRepository;
import com.ambar.core.sharelinks.domain.ShareLinkStatus;
import java.time.Clock;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ResolveShareLinkUseCase {

    private final ShareLinkRepository repository;
    private final Clock clock;

    public ResolveShareLinkUseCase(ShareLinkRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    @Transactional(readOnly = true)
    public ShareLink execute(String token) {
        if (token == null || token.isBlank()) {
            throw new IllegalArgumentException("token is required");
        }
        var link = repository
                .findByToken(token)
                .orElseThrow(() -> new IllegalArgumentException("invalid share token"));
        if (link.statusAt(clock.instant()) != ShareLinkStatus.ACTIVE) {
            throw new IllegalArgumentException("share token is not active");
        }
        return link;
    }
}
