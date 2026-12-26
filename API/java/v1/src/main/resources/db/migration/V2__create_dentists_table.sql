CREATE TABLE dentists
(
    id         UUID PRIMARY KEY,
    person_id  UUID                     NOT NULL,
    gdc_number TEXT                     NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL
);

