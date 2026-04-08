package com.ambar.core.exports.application;

import com.ambar.core.exports.domain.ExportFormat;
import com.ambar.core.exports.domain.ExportJob;
import com.ambar.core.exports.domain.ExportJobRepository;
import java.time.Clock;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateExportUseCase {

    private final ExportJobRepository repository;
    private final Clock clock;

    public CreateExportUseCase(ExportJobRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    @Transactional
    public ExportJob execute(String ownerAccountId, String resourceType, String resourceId, ExportFormat format) {
        if (ownerAccountId == null || ownerAccountId.isBlank()) {
            throw new IllegalArgumentException("ownerAccountId is required");
        }
        if (resourceType == null || resourceType.isBlank()) {
            throw new IllegalArgumentException("resourceType is required");
        }
        if (resourceId == null || resourceId.isBlank()) {
            throw new IllegalArgumentException("resourceId is required");
        }
        var now = clock.instant();
        var created = ExportJob.createNew(ownerAccountId, resourceType, resourceId, format, now);

        // Interaction 1 scaffold: simulate immediate completion with deterministic path.
        var completed = created.markCompleted(now, "/api/exports/" + created.id() + "/download");
        return repository.save(completed);
    }
}
