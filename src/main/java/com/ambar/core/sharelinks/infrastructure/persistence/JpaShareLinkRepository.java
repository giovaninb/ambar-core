package com.ambar.core.sharelinks.infrastructure.persistence;

import com.ambar.core.sharelinks.domain.ShareLink;
import com.ambar.core.sharelinks.domain.ShareLinkRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public class JpaShareLinkRepository implements ShareLinkRepository {

    private final ShareLinkEntityRepository delegate;

    public JpaShareLinkRepository(ShareLinkEntityRepository delegate) {
        this.delegate = delegate;
    }

    @Override
    public ShareLink save(ShareLink link) {
        var entity = ShareLinkPersistenceMapper.toEntity(link);
        return ShareLinkPersistenceMapper.toDomain(delegate.save(entity));
    }

    @Override
    public Optional<ShareLink> findByIdAndOwnerAccountId(UUID id, String ownerAccountId) {
        return delegate.findByIdAndOwnerAccountId(id, ownerAccountId).map(ShareLinkPersistenceMapper::toDomain);
    }

    @Override
    public List<ShareLink> findByOwnerAccountId(String ownerAccountId) {
        return delegate.findByOwnerAccountIdOrderByCreatedAtDesc(ownerAccountId).stream()
                .map(ShareLinkPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<ShareLink> findByToken(String token) {
        return delegate.findByToken(token).map(ShareLinkPersistenceMapper::toDomain);
    }
}
