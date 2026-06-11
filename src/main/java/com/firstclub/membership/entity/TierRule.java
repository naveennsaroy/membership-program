package com.firstclub.membership.entity;

import com.firstclub.membership.enums.RuleType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tier_rules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TierRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "tier_id")
    private MembershipTier tier;

    @Enumerated(EnumType.STRING)
    private RuleType ruleType;

    private String threshold;

    private Boolean active;
}