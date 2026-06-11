package com.firstclub.membership.controller;

import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.dto.SubscriptionResponse;
import com.firstclub.membership.service.SubscriptionService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @Operation(summary = "Create a new subscription")
    @PostMapping
    public SubscriptionResponse subscribe(
            @RequestBody
            @Valid
            SubscribeRequest request) {

        return subscriptionService.subscribe(request);
    }

    @Operation(summary = "Get active subscription by user")
    @GetMapping("/user/{userId}")
    public SubscriptionResponse getSubscription(
            @PathVariable Long userId) {

        return subscriptionService.getSubscriptionByUserId(userId);
    }

    @Operation(summary = "Cancel subscription")
    @PutMapping("/{id}/cancel")
    public SubscriptionResponse cancelSubscription(
            @PathVariable Long id) {

        return subscriptionService.cancelSubscription(id);
    }

    @Operation(summary = "Upgrade subscription tier")
    @PutMapping("/{id}/upgrade")
    public SubscriptionResponse upgradeTier(
            @PathVariable Long id) {

        return subscriptionService.upgradeTier(id);
    }

    @Operation(summary = "Downgrade subscription tier")
    @PutMapping("/{id}/downgrade")
    public SubscriptionResponse downgradeTier(
            @PathVariable Long id) {

        return subscriptionService.downgradeTier(id);
    }
}