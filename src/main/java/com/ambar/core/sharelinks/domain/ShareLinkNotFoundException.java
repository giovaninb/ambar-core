package com.ambar.core.sharelinks.domain;

import com.ambar.core.shared.exception.NotFoundException;
import java.util.UUID;

public class ShareLinkNotFoundException extends NotFoundException {

    public ShareLinkNotFoundException(UUID id) {
        super("Share link not found: " + id);
    }
}
