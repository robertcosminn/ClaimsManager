package org.endava.claimsmanager.controller;

import org.endava.claimsmanager.dto.ClaimCreateRequest;
import org.endava.claimsmanager.entity.Claim;
import org.endava.claimsmanager.service.ClaimService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/claims")
public class ClaimController {
    private final ClaimService claimService;

    public ClaimController(ClaimService claimService){
        this.claimService = claimService;
    }

    @PostMapping
    public Claim createClaim(@RequestBody ClaimCreateRequest request){
        return claimService.createClaim(request);
    }

    @PostMapping("/{id}/approve")
    public Claim approveClaim(@PathVariable Long id){
        return claimService.approveClaim(id);
    }

    @GetMapping("/{id}")
    public Claim getClaim(@PathVariable Long id){
        return claimService.getClaim(id);
    }


}
