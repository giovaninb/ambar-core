package com.ambar.core.exports.infrastructure.persistence;

import com.ambar.core.exports.domain.ExportJob;
import com.ambar.core.exports.domain.ExportJobRepository;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public class JpaExportJobRepository implements ExportJobRepository {

    private final ExportJobEntityRepository delegate;

    public JpaExportJobRepository(ExportJobEntityRepository delegate) {
        this.delegate = delegate;
    }

    @Override
    public ExportJob save(ExportJob job) {
        var entity = ExportJobPersistenceMapper.toEntity(job);
        return ExportJobPersistenceMapper.toDomain(delegate.save(entity));
    }

    @Override
    public Optional<ExportJob> findByIdAndOwnerAccountId(UUID id, String ownerAccountId) {
        return delegate.findByIdAndOwnerAccountId(id, ownerAccountId).map(ExportJobPersistenceMapper::toDomain);
    }
}
