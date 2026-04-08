package com.ambar.core.exports.domain;

import com.ambar.core.shared.exception.NotFoundException;
import java.util.UUID;

public class ExportJobNotFoundException extends NotFoundException {

    public ExportJobNotFoundException(UUID id) {
        super("Export job not found: " + id);
    }
}
