package com.ambar.core.sharelinks.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ShareLinkRepository {
    ShareLink save(ShareLink link);

    Optional<ShareLink> findByIdAndOwnerAccountId(UUID id, String ownerAccountId);

    List<ShareLink> findByOwnerAccountId(String ownerAccountId);

    Optional<ShareLink> findByToken(String token);
}
