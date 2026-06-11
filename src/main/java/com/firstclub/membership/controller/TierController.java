package com.firstclub.membership.controller;

import com.firstclub.membership.entity.MembershipTier;
import com.firstclub.membership.service.TierEvaluationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tiers")
@RequiredArgsConstructor
public class TierController {

    private final TierEvaluationService
            tierEvaluationService;

    @PostMapping("/evaluate/{userId}")
    public MembershipTier evaluateTier(
            @PathVariable Long userId) {

        return tierEvaluationService
                .evaluateTier(userId);
    }
}