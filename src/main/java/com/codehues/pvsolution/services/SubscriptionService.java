package com.codehues.pvsolution.services;


import com.codehues.pvsolution.payloads.SubscriptionDto;
import com.codehues.pvsolution.payloads.SubscriptionResponse;
import com.codehues.pvsolution.payloads.UserDto;

public interface SubscriptionService {
	SubscriptionResponse createSubscription(Integer userId, String plan, Integer planDuration);
	SubscriptionDto getPlanByUserId(Integer userId);
	SubscriptionDto updatePlanByUserId(String plan,Integer userId);
	SubscriptionResponse extendPlan(Integer userId, Integer planDuration);
	UserDto deletePlanByUserId(Integer userId);
}
