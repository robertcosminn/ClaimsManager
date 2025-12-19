package org.endava.claimsmanager.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ClaimCreateRequest {

    private Long policyId;
    private BigDecimal claimAmount;
}
