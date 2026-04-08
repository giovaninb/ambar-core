CREATE TABLE exports (
    id UUID PRIMARY KEY,
    owner_account_id VARCHAR(64) NOT NULL,
    resource_type VARCHAR(64) NOT NULL,
    resource_id VARCHAR(128) NOT NULL,
    format VARCHAR(32) NOT NULL,
    status VARCHAR(32) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    download_path VARCHAR(500)
);

CREATE INDEX idx_exports_owner_account_id ON exports (owner_account_id);
