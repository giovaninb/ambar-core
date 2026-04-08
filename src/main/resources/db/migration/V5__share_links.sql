CREATE TABLE share_links (
    id UUID PRIMARY KEY,
    owner_account_id VARCHAR(64) NOT NULL,
    token VARCHAR(128) NOT NULL,
    resource_type VARCHAR(64) NOT NULL,
    resource_id VARCHAR(128) NOT NULL,
    expires_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL,
    revoked_at TIMESTAMP
);

CREATE UNIQUE INDEX uq_share_links_token ON share_links (token);
CREATE INDEX idx_share_links_owner_account_id ON share_links (owner_account_id);
