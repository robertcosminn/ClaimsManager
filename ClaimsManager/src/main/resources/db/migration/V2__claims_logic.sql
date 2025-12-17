CREATE OR REPLACE FUNCTION fn_max_approvable_amount(p_policy_id BIGINT)
RETURNS NUMERIC(15,2)
LANGUAGE plpgsql
AS $$
DECLARE
v_coverage NUMERIC(15,2);
BEGIN
SELECT coverage_amount
INTO v_coverage
FROM policy
WHERE id = p_policy_id;

IF v_coverage IS NULL THEN
        RAISE EXCEPTION 'Policy % not found', p_policy_id;
END IF;

RETURN ROUND(v_coverage * 0.8, 2);
END;
$$;



CREATE OR REPLACE PROCEDURE sp_approve_claim(p_claim_id BIGINT)
    LANGUAGE plpgsql
AS $$
DECLARE
    v_policy_id      BIGINT;
    v_claim_amount   NUMERIC(15,2);
    v_max_approvable NUMERIC(15,2);
    v_approved       NUMERIC(15,2);
BEGIN
    -- luăm claim-ul
    SELECT policy_id, claim_amount
    INTO v_policy_id, v_claim_amount
    FROM claim
    WHERE id = p_claim_id;

    IF v_policy_id IS NULL THEN
        RAISE EXCEPTION 'Claim % not found', p_claim_id;
    END IF;

    -- cât putem aproba maxim pentru polița asta
    v_max_approvable := fn_max_approvable_amount(v_policy_id);

    -- approved = minimul dintre cât cere clientul și cât putem aproba
    v_approved := LEAST(v_claim_amount, v_max_approvable);

    IF v_approved > 0 THEN
        UPDATE claim
        SET approved_amount = v_approved,
            status          = 'APPROVED'
        WHERE id = p_claim_id;
    ELSE
        UPDATE claim
        SET approved_amount = 0,
            status          = 'REJECTED'
        WHERE id = p_claim_id;
    END IF;
END;
$$;
