package org.endava.claimsmanager.service;

import org.endava.claimsmanager.dto.ClaimCreateRequest;
import org.endava.claimsmanager.entity.Claim;
import org.endava.claimsmanager.entity.Policy;
import org.endava.claimsmanager.repository.ClaimRepository;
import org.endava.claimsmanager.repository.PolicyRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ClaimService {

    private final ClaimRepository claimRepository;
    private final PolicyRepository policyRepository;
    private final JdbcTemplate jdbcTemplate;

    public ClaimService(
            ClaimRepository claimRepository,
            PolicyRepository policyRepository,
            JdbcTemplate jdbcTemplate
    ) {
        this.claimRepository = claimRepository;
        this.policyRepository = policyRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    public Claim createClaim(ClaimCreateRequest request) {
        // 1. verificăm că există polița
        Policy policy = policyRepository.findById(request.getPolicyId())
                .orElseThrow(() -> new IllegalArgumentException("Policy not found"));

        // 2. construim obiectul Claim
        Claim claim = new Claim();
        claim.setPolicyId(policy.getId());
        claim.setClaimAmount(request.getClaimAmount());
        claim.setStatus("NEW");
        claim.setCreatedAt(LocalDateTime.now());
        claim.setApprovedAmount(null);

        // 3. salvăm
        return claimRepository.save(claim);
    }

    public Claim approveClaim(Long claimId) {
        // apelăm procedura din Postgres
        jdbcTemplate.update("CALL sp_approve_claim(?)", claimId);

        // citim din nou claim-ul din DB, cu status/approved_amount actualizate
        return claimRepository.findById(claimId)
                .orElseThrow(() -> new IllegalArgumentException("Claim not found after approval"));
    }

    public Claim getClaim(Long id) {
        return claimRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Claim not found"));
    }

}
