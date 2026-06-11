package com.firstclub.membership.strategy;

import com.firstclub.membership.entity.User;
import org.springframework.stereotype.Component;

@Component
public class MonthlySpendStrategy
        implements TierEvaluationStrategy {

    @Override
    public boolean qualifies(
            User user,
            String threshold) {

        double requiredSpend =
                Double.parseDouble(threshold);

        double userSpend = 25000;

        return userSpend >= requiredSpend;
    }
}