package com.ambar.core.sharelinks.application;

import com.ambar.core.sharelinks.domain.ShareLink;
import com.ambar.core.sharelinks.domain.ShareLinkRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ListShareLinksUseCase {

    private final ShareLinkRepository repository;

    public ListShareLinksUseCase(ShareLinkRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ShareLink> execute(String ownerAccountId) {
        return repository.findByOwnerAccountId(ownerAccountId);
    }
}
