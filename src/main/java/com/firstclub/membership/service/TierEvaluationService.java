package com.firstclub.membership.service;

import com.firstclub.membership.entity.MembershipTier;
import com.firstclub.membership.entity.TierRule;
import com.firstclub.membership.entity.User;
import com.firstclub.membership.exception.ResourceNotFoundException;
import com.firstclub.membership.factory.TierStrategyFactory;
import com.firstclub.membership.repository.TierRuleRepository;
import com.firstclub.membership.repository.UserRepository;
import com.firstclub.membership.strategy.TierEvaluationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TierEvaluationService {

    private final UserRepository userRepository;
    private final TierRuleRepository tierRuleRepository;
    private final TierStrategyFactory strategyFactory;

    public MembershipTier evaluateTier(
            Long userId) {

        User user =
                userRepository.findById(userId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "User not found"));

        List<TierRule> rules =
                tierRuleRepository.findByActiveTrue();

        MembershipTier bestTier = null;

        for (TierRule rule : rules) {

            TierEvaluationStrategy strategy =
                    strategyFactory.getStrategy(
                            rule.getRuleType());

            boolean qualifies =
                    strategy.qualifies(
                            user,
                            rule.getThreshold());

            if (qualifies) {

                if (bestTier == null ||
                        rule.getTier().getPriority() >
                                bestTier.getPriority()) {

                    bestTier = rule.getTier();
                }
            }
        }

        return bestTier;
    }
}