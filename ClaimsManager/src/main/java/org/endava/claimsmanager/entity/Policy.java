package org.endava.claimsmanager.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "policy")
@Getter
@Setter
@AllArgsConstructor
@ToString
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "insured_person_id", nullable = false)
    private Long insuredPersonId;  // FK, îl ținem ca ID simplu

    @Column(name = "policy_type", nullable = false, length = 50)
    private String policyType;

    @Column(name = "coverage_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal coverageAmount;

    @Column(name = "annual_premium", nullable = false, precision = 15, scale = 2)
    private BigDecimal annualPremium;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    public Policy() {

    }
}
