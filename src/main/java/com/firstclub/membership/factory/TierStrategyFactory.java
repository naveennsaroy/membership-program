package com.firstclub.membership.factory;

import com.firstclub.membership.enums.RuleType;
import com.firstclub.membership.strategy.CohortStrategy;
import com.firstclub.membership.strategy.MonthlySpendStrategy;
import com.firstclub.membership.strategy.OrderCountStrategy;
import com.firstclub.membership.strategy.TierEvaluationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TierStrategyFactory {

    private final OrderCountStrategy orderCountStrategy;
    private final MonthlySpendStrategy monthlySpendStrategy;
    private final CohortStrategy cohortStrategy;

    public TierEvaluationStrategy getStrategy(
            RuleType ruleType) {

        return switch (ruleType) {

            case ORDER_COUNT ->
                    orderCountStrategy;

            case MONTHLY_SPEND ->
                    monthlySpendStrategy;

            case COHORT ->
                    cohortStrategy;
        };
    }
}