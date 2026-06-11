package com.firstclub.membership.strategy;

import com.firstclub.membership.entity.User;

public interface TierEvaluationStrategy {

    boolean qualifies(
            User user,
            String threshold
    );
}