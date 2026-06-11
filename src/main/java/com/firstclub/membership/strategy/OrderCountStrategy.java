package com.firstclub.membership.strategy;

import com.firstclub.membership.entity.User;
import org.springframework.stereotype.Component;

@Component
public class OrderCountStrategy
        implements TierEvaluationStrategy {

    @Override
    public boolean qualifies(
            User user,
            String threshold) {

        // Placeholder implementation
        // Later can integrate with Order Service

        int requiredOrders =
                Integer.parseInt(threshold);

        int userOrders = 15;

        return userOrders >= requiredOrders;
    }
}