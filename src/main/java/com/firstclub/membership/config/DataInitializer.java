package com.firstclub.membership.config;

import com.firstclub.membership.entity.Benefit;
import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.entity.MembershipTier;
import com.firstclub.membership.entity.TierRule;
import com.firstclub.membership.entity.User;
import com.firstclub.membership.enums.PlanType;
import com.firstclub.membership.enums.RuleType;
import com.firstclub.membership.enums.TierType;
import com.firstclub.membership.repository.BenefitRepository;
import com.firstclub.membership.repository.MembershipPlanRepository;
import com.firstclub.membership.repository.MembershipTierRepository;
import com.firstclub.membership.repository.TierRuleRepository;
import com.firstclub.membership.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final MembershipPlanRepository planRepository;
    private final MembershipTierRepository tierRepository;
    private final UserRepository userRepository;
    private final TierRuleRepository tierRuleRepository;
    private final BenefitRepository benefitRepository;

    @Bean
    CommandLineRunner initData() {

        return args -> {

            // Membership Plans
            if (planRepository.count() == 0) {

                planRepository.save(
                        MembershipPlan.builder()
                                .planType(PlanType.MONTHLY)
                                .durationDays(30)
                                .price(new BigDecimal("499"))
                                .build()
                );

                planRepository.save(
                        MembershipPlan.builder()
                                .planType(PlanType.QUARTERLY)
                                .durationDays(90)
                                .price(new BigDecimal("1299"))
                                .build()
                );

                planRepository.save(
                        MembershipPlan.builder()
                                .planType(PlanType.YEARLY)
                                .durationDays(365)
                                .price(new BigDecimal("3999"))
                                .build()
                );
            }

            // Membership Tiers
            if (tierRepository.count() == 0) {

                tierRepository.save(
                        MembershipTier.builder()
                                .tierType(TierType.SILVER)
                                .priority(1)
                                .build()
                );

                tierRepository.save(
                        MembershipTier.builder()
                                .tierType(TierType.GOLD)
                                .priority(2)
                                .build()
                );

                tierRepository.save(
                        MembershipTier.builder()
                                .tierType(TierType.PLATINUM)
                                .priority(3)
                                .build()
                );
            }

            // Sample User
            if (userRepository.count() == 0) {

                userRepository.save(
                        User.builder()
                                .name("John Doe")
                                .email("john@firstclub.com")
                                .cohort("REGULAR")
                                .build()
                );
            }

            // Benefits
            if (benefitRepository.count() == 0) {

                Benefit freeDelivery =
                        benefitRepository.save(
                                Benefit.builder()
                                        .name("FREE_DELIVERY")
                                        .description("Free delivery on all orders")
                                        .benefitValue("UNLIMITED")
                                        .build()
                        );

                Benefit prioritySupport =
                        benefitRepository.save(
                                Benefit.builder()
                                        .name("PRIORITY_SUPPORT")
                                        .description("Priority customer support")
                                        .benefitValue("24x7")
                                        .build()
                        );

                Benefit discount =
                        benefitRepository.save(
                                Benefit.builder()
                                        .name("DISCOUNT")
                                        .description("Membership discount")
                                        .benefitValue("10%")
                                        .build()
                        );

                MembershipTier gold =
                        tierRepository.findAll()
                                .stream()
                                .filter(t -> t.getTierType() == TierType.GOLD)
                                .findFirst()
                                .orElseThrow();

                MembershipTier platinum =
                        tierRepository.findAll()
                                .stream()
                                .filter(t -> t.getTierType() == TierType.PLATINUM)
                                .findFirst()
                                .orElseThrow();

                gold.getBenefits().add(discount);

                platinum.getBenefits().add(discount);
                platinum.getBenefits().add(prioritySupport);
                platinum.getBenefits().add(freeDelivery);

                tierRepository.save(gold);
                tierRepository.save(platinum);
            }

            // Tier Qualification Rules
            if (tierRuleRepository.count() == 0) {

                MembershipTier gold =
                        tierRepository.findAll()
                                .stream()
                                .filter(t -> t.getTierType() == TierType.GOLD)
                                .findFirst()
                                .orElseThrow();

                MembershipTier platinum =
                        tierRepository.findAll()
                                .stream()
                                .filter(t -> t.getTierType() == TierType.PLATINUM)
                                .findFirst()
                                .orElseThrow();

                tierRuleRepository.save(
                        TierRule.builder()
                                .tier(gold)
                                .ruleType(RuleType.ORDER_COUNT)
                                .threshold("10")
                                .active(true)
                                .build()
                );

                tierRuleRepository.save(
                        TierRule.builder()
                                .tier(platinum)
                                .ruleType(RuleType.MONTHLY_SPEND)
                                .threshold("20000")
                                .active(true)
                                .build()
                );

                tierRuleRepository.save(
                        TierRule.builder()
                                .tier(platinum)
                                .ruleType(RuleType.COHORT)
                                .threshold("VIP")
                                .active(true)
                                .build()
                );
            }
        };
    }
}