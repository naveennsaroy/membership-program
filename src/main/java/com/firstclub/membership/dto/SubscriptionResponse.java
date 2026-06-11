package com.firstclub.membership.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class SubscriptionResponse {

    private Long subscriptionId;

    private String userName;

    private String plan;

    private String tier;

    private LocalDate startDate;

    private LocalDate endDate;

    private String status;
}