package com.ambar.core.exports.application;

import com.ambar.core.exports.domain.ExportJob;
import com.ambar.core.exports.domain.ExportJobNotFoundException;
import com.ambar.core.exports.domain.ExportJobRepository;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetExportUseCase {

    private final ExportJobRepository repository;

    public GetExportUseCase(ExportJobRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public ExportJob execute(UUID exportId, String ownerAccountId) {
        return repository.findByIdAndOwnerAccountId(exportId, ownerAccountId).orElseThrow(() -> new ExportJobNotFoundException(exportId));
    }
}
