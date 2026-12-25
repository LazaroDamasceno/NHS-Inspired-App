CREATE TABLE persons
(
    id           UUID PRIMARY KEY,
    first_name   TEXT                     NOT NULL,
    middle_name  TEXT                     NOT NULL,
    last_name    TEXT                     NOT NULL,
    identifier   TEXT                     NOT NULL UNIQUE,
    email        TEXT                     NOT NULL UNIQUE,
    birth_date   DATE                     NOT NULL,
    phone_number TEXT                     NOT NULL,
    gender       TEXT                     NOT NULL,
    created_at   TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE TABLE physicians
(
    id         UUID PRIMARY KEY,
    person_id  UUID                     NOT NULL,
    gmc_number TEXT                     NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL
);