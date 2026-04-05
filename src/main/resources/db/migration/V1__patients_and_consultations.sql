CREATE TABLE patients (
    id UUID PRIMARY KEY,
    display_name VARCHAR(255) NOT NULL,
    owner_account_id VARCHAR(64),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

CREATE TABLE consultations (
    id UUID PRIMARY KEY,
    patient_id UUID NOT NULL,
    occurred_on TIMESTAMP NOT NULL,
    status VARCHAR(32) NOT NULL,
    visit_type VARCHAR(32),
    reason VARCHAR(4000) NOT NULL DEFAULT '',
    instructions VARCHAR(8000) NOT NULL DEFAULT '',
    requested_exams VARCHAR(8000) NOT NULL DEFAULT '',
    next_steps VARCHAR(8000) NOT NULL DEFAULT '',
    professional VARCHAR(500) NOT NULL DEFAULT '',
    specialty VARCHAR(500) NOT NULL DEFAULT '',
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_consultation_patient FOREIGN KEY (patient_id) REFERENCES patients (id)
);

CREATE INDEX idx_consultations_patient ON consultations (patient_id);
