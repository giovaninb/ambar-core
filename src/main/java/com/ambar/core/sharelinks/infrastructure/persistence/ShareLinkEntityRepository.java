package com.ambar.core.sharelinks.infrastructure.persistence;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShareLinkEntityRepository extends JpaRepository<ShareLinkEntity, UUID> {
    Optional<ShareLinkEntity> findByIdAndOwnerAccountId(UUID id, String ownerAccountId);

    List<ShareLinkEntity> findByOwnerAccountIdOrderByCreatedAtDesc(String ownerAccountId);

    Optional<ShareLinkEntity> findByToken(String token);
}
