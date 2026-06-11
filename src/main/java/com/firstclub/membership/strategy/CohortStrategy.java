package com.firstclub.membership.strategy;

import com.firstclub.membership.entity.User;
import org.springframework.stereotype.Component;

@Component
public class CohortStrategy
        implements TierEvaluationStrategy {

    @Override
    public boolean qualifies(
            User user,
            String threshold) {

        return threshold.equalsIgnoreCase(
                user.getCohort());
    }
}