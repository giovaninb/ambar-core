package com.ambar.core.sharelinks.api;

import com.ambar.core.sharelinks.domain.ShareLink;
import java.time.Instant;

public record ShareLinkResolvedResponse(String resourceType, String resourceId, Instant expiresAt) {

    public static ShareLinkResolvedResponse from(ShareLink link) {
        return new ShareLinkResolvedResponse(link.resourceType(), link.resourceId(), link.expiresAt());
    }
}
