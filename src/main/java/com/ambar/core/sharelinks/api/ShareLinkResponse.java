package com.ambar.core.sharelinks.api;

import com.ambar.core.sharelinks.domain.ShareLink;
import com.ambar.core.sharelinks.domain.ShareLinkStatus;
import java.time.Instant;
import java.util.UUID;

public record ShareLinkResponse(
        UUID id, String token, String resourceType, String resourceId, Instant expiresAt, ShareLinkStatus status) {

    public static ShareLinkResponse from(ShareLink link, Instant now) {
        return new ShareLinkResponse(
                link.id(), link.token(), link.resourceType(), link.resourceId(), link.expiresAt(), link.statusAt(now));
    }
}
