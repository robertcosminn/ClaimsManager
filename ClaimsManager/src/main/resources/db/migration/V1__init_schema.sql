CREATE TABLE insured_person (
                                id           BIGSERIAL PRIMARY KEY,
                                full_name    VARCHAR(200) NOT NULL,
                                birth_date   DATE         NOT NULL
);

CREATE TABLE policy (
                        id                BIGSERIAL PRIMARY KEY,
                        insured_person_id BIGINT      NOT NULL REFERENCES insured_person(id),
                        policy_type       VARCHAR(50) NOT NULL,
                        coverage_amount   NUMERIC(15,2) NOT NULL,
                        annual_premium    NUMERIC(15,2) NOT NULL,
                        start_date        DATE         NOT NULL,
                        end_date          DATE         NOT NULL
);

CREATE TABLE claim (
                       id              BIGSERIAL PRIMARY KEY,
                       policy_id       BIGINT      NOT NULL REFERENCES policy(id),
                       claim_amount    NUMERIC(15,2) NOT NULL,
                       status          VARCHAR(20) NOT NULL,
                       created_at      TIMESTAMP   NOT NULL DEFAULT NOW(),
                       approved_amount NUMERIC(15,2)
);

-- opțional: mici constrângeri pe valori
ALTER TABLE claim
    ADD CONSTRAINT claim_status_chk
        CHECK (status IN ('NEW', 'APPROVED', 'REJECTED'));
