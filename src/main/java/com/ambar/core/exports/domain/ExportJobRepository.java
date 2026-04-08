package com.ambar.core.exports.domain;

import java.util.Optional;
import java.util.UUID;

public interface ExportJobRepository {
    ExportJob save(ExportJob job);

    Optional<ExportJob> findByIdAndOwnerAccountId(UUID id, String ownerAccountId);
}
