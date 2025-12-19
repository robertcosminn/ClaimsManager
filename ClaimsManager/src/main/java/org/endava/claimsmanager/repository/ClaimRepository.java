package org.endava.claimsmanager.repository;

import org.endava.claimsmanager.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
}
