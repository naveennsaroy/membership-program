package com.firstclub.membership.service;

import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.dto.SubscriptionResponse;
import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.entity.MembershipTier;
import com.firstclub.membership.entity.Subscription;
import com.firstclub.membership.entity.User;
import com.firstclub.membership.enums.SubscriptionStatus;
import com.firstclub.membership.exception.ResourceNotFoundException;
import com.firstclub.membership.repository.MembershipPlanRepository;
import com.firstclub.membership.repository.MembershipTierRepository;
import com.firstclub.membership.repository.SubscriptionRepository;
import com.firstclub.membership.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.firstclub.membership.enums.TierType;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final UserRepository userRepository;
    private final MembershipPlanRepository planRepository;
    private final MembershipTierRepository tierRepository;
    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionResponse subscribe(
            SubscribeRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        if (subscriptionRepository.existsByUserIdAndStatus(
                user.getId(),
                SubscriptionStatus.ACTIVE)) {

            throw new IllegalStateException(
                    "User already has an active subscription");
        }

        MembershipPlan plan = planRepository.findById(
                        request.getPlanId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Plan not found"));

        MembershipTier tier = tierRepository.findById(
                        request.getTierId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tier not found"));

        LocalDate startDate = LocalDate.now();

        LocalDate endDate =
                startDate.plusDays(plan.getDurationDays());

        Subscription subscription =
                Subscription.builder()
                        .user(user)
                        .plan(plan)
                        .tier(tier)
                        .startDate(startDate)
                        .endDate(endDate)
                        .status(SubscriptionStatus.ACTIVE)
                        .build();

        Subscription saved =
                subscriptionRepository.save(subscription);

        return mapToResponse(saved);
    }

    public SubscriptionResponse getSubscriptionByUserId(
            Long userId) {

        Subscription subscription =
                subscriptionRepository
                        .findByUserIdAndStatus(
                                userId,
                                SubscriptionStatus.ACTIVE)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Subscription not found"));

        return mapToResponse(subscription);
    }

    public SubscriptionResponse cancelSubscription(
            Long subscriptionId) {

        Subscription subscription =
                subscriptionRepository.findById(
                                subscriptionId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Subscription not found"));

        subscription.setStatus(
                SubscriptionStatus.CANCELLED);

        Subscription saved =
                subscriptionRepository.save(subscription);

        return mapToResponse(saved);
    }

    public SubscriptionResponse upgradeTier(
                Long subscriptionId) {

        Subscription subscription =
                subscriptionRepository.findById(subscriptionId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Subscription not found"));

        MembershipTier currentTier =
                subscription.getTier();

        if(currentTier.getTierType() == TierType.PLATINUM) {
                throw new IllegalStateException(
                        "Already at highest tier");
        }

        TierType nextTier =
                currentTier.getTierType() == TierType.SILVER
                        ? TierType.GOLD
                        : TierType.PLATINUM;

        MembershipTier upgradedTier =
                tierRepository.findByTierType(nextTier)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Tier not found"));

        subscription.setTier(upgradedTier);

        Subscription saved =
                subscriptionRepository.save(subscription);

        return mapToResponse(saved);
        }

        public SubscriptionResponse downgradeTier(
                Long subscriptionId) {

        Subscription subscription =
                subscriptionRepository.findById(subscriptionId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Subscription not found"));

        MembershipTier currentTier =
                subscription.getTier();

        if(currentTier.getTierType() == TierType.SILVER) {
                throw new IllegalStateException(
                        "Already at lowest tier");
        }

        TierType lowerTier =
                currentTier.getTierType() == TierType.PLATINUM
                        ? TierType.GOLD
                        : TierType.SILVER;

        MembershipTier downgradedTier =
                tierRepository.findByTierType(lowerTier)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Tier not found"));

        subscription.setTier(downgradedTier);

        Subscription saved =
                subscriptionRepository.save(subscription);

        return mapToResponse(saved);
        }

    private SubscriptionResponse mapToResponse(
            Subscription subscription) {

        return SubscriptionResponse.builder()
                .subscriptionId(
                        subscription.getId())
                .userName(
                        subscription.getUser().getName())
                .plan(
                        subscription.getPlan()
                                .getPlanType()
                                .name())
                .tier(
                        subscription.getTier()
                                .getTierType()
                                .name())
                .startDate(
                        subscription.getStartDate())
                .endDate(
                        subscription.getEndDate())
                .status(
                        subscription.getStatus()
                                .name())
                .build();
    }
}