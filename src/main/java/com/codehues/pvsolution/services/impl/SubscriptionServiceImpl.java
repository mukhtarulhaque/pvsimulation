package com.codehues.pvsolution.services.impl;

import java.time.LocalDate;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codehues.pvsolution.entities.Subscription;
import com.codehues.pvsolution.entities.User;
import com.codehues.pvsolution.exceptions.ResourceNotFoundException;
import com.codehues.pvsolution.payloads.SubscriptionDto;
import com.codehues.pvsolution.payloads.SubscriptionResponse;
import com.codehues.pvsolution.payloads.UserDto;
import com.codehues.pvsolution.repositories.SubscriptionRepo;
import com.codehues.pvsolution.repositories.UserRepo;
import com.codehues.pvsolution.services.SubscriptionService;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {

	@Autowired
	private UserRepo userRepo;

	@Autowired
	private SubscriptionRepo subscriptionRepo;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public SubscriptionResponse createSubscription(Integer userId, String plan, Integer planDuration) {
		// TODO Auto-generated method stub
		Subscription subscription = new Subscription();
		User user = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found", " :ID", userId));
		Subscription subscribedPlan = this.subscriptionRepo.findByUser(user);
		if (subscribedPlan == null) {
			subscription.setUser(user);
			subscription.setPlan(plan);
			subscription.setStartDate(LocalDate.now());
			subscription.setEndDate(LocalDate.now().plusMonths(planDuration)); // (planDuration is in month)
			subscription.setActive(true);
			if (planDuration == 1) {
				this.subscriptionRepo.save(subscription);
				return new SubscriptionResponse(
						"User has been subscribed with plan " + plan + " for " + planDuration + " month!", true);
			} else if (planDuration > 1) {
				this.subscriptionRepo.save(subscription);
				return new SubscriptionResponse(
						"User has been subscribed with plan " + plan + " for " + planDuration + " months!", true);
			} else
				return new SubscriptionResponse("Period of Subscription must be for at least one month!", false);

		} else {
			return new SubscriptionResponse("User has been already been subscribed with plan "
					+ subscribedPlan.getPlan() + "! Expiring on " + subscribedPlan.getEndDate(), false);
		}
	}

	@Override
	public SubscriptionDto getPlanByUserId(Integer userId) {
		// TODO Auto-generated method stub
		User user = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found", " :ID", userId));
		
		Subscription plan = this.subscriptionRepo.findByUser(user);
		if(plan==null)
				return null; 
		return this.modelMapper.map(plan, SubscriptionDto.class);
	}

	@Override
	public SubscriptionDto updatePlanByUserId(String plan, Integer userId) {
		// TODO Auto-generated method stub
		User user = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found", " :ID", userId));
		Subscription subscribedPlan = this.subscriptionRepo.findByUser(user);
		if(subscribedPlan==null)
			return null;
		subscribedPlan.setPlan(plan);
		this.subscriptionRepo.save(subscribedPlan);
		return this.modelMapper.map(subscribedPlan, SubscriptionDto.class);
	}

	@Override
	public UserDto deletePlanByUserId(Integer userId) {
		// TODO Auto-generated method stub
		User user = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found", " :ID", userId));
		Subscription subscribedPlan = this.subscriptionRepo.findByUser(user);
		if(subscribedPlan==null)
			return null;
		this.subscriptionRepo.delete(subscribedPlan);
		return this.modelMapper.map(user, UserDto.class);
	}

	@Override
	public SubscriptionResponse extendPlan(Integer userId, Integer planDuration) {
		// TODO Auto-generated method stub
		User user = this.userRepo.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found", " :ID", userId));
		Subscription subscribedPlan = this.subscriptionRepo.findByUser(user);
		if (subscribedPlan == null) {
			return new SubscriptionResponse("User does not have any subscription plan!", false);
		} else {
			if (planDuration > 1 || planDuration == 1) {
				subscribedPlan.setEndDate(subscribedPlan.getEndDate().plusMonths(planDuration));
				this.subscriptionRepo.save(subscribedPlan);
				return new SubscriptionResponse("Subscription plan " + subscribedPlan.getPlan()
						+ " has been extended by " + planDuration + " months!", true);
			} else
				return new SubscriptionResponse("Period of Subscription must be for at least one month!", false);
		}
	}
}
