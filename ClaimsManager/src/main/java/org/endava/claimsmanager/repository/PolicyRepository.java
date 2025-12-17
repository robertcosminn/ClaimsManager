package org.endava.claimsmanager.repository;

import org.endava.claimsmanager.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRepository extends JpaRepository<Policy, Long> {
}
