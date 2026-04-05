CREATE TABLE symptoms (
    id UUID PRIMARY KEY,
    patient_id UUID NOT NULL,
    observed_at TIMESTAMP NOT NULL,
    name VARCHAR(255) NOT NULL,
    severity INTEGER,
    notes VARCHAR(4000) NOT NULL DEFAULT '',
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_symptom_patient FOREIGN KEY (patient_id) REFERENCES patients (id)
);

CREATE TABLE records (
    id UUID PRIMARY KEY,
    patient_id UUID NOT NULL,
    recorded_at TIMESTAMP NOT NULL,
    type VARCHAR(32) NOT NULL,
    title VARCHAR(255) NOT NULL,
    content VARCHAR(8000) NOT NULL DEFAULT '',
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_record_patient FOREIGN KEY (patient_id) REFERENCES patients (id)
);

CREATE INDEX idx_symptoms_patient_observed_at ON symptoms (patient_id, observed_at);
CREATE INDEX idx_records_patient_recorded_at ON records (patient_id, recorded_at);
