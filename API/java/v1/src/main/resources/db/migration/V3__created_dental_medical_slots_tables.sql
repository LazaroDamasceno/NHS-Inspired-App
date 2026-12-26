CREATE TABLE dental_slots
(
    id UUID PRIMARY KEY,
    scheduled_at TIMESTAMP NOT NULL,
    dentist_id UUID NOT NULL REFERENCES dentists(id),
    status TEXT NOT NULL,
    modified_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE medical_slots
(
    id UUID PRIMARY KEY,
    scheduled_at TIMESTAMP NOT NULL,
    medical_id UUID NOT NULL REFERENCES physicians(id),
    status TEXT NOT NULL,
    modified_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL
);
