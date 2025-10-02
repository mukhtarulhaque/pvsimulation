package com.codehues.pvsolution.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codehues.pvsolution.payloads.SubscriptionDto;
import com.codehues.pvsolution.payloads.SubscriptionResponse;
import com.codehues.pvsolution.payloads.UserDto;
import com.codehues.pvsolution.services.SubscriptionService;

@RestController
@RequestMapping("api/subscription")
public class SubscriptionController {

	@Autowired
	private SubscriptionService subscriptionService;
	
	@CrossOrigin(origins = "http://localhost:3000")
	@PostMapping("/subscribe/{userId}/plan/{plan}/months/{months}")
	public ResponseEntity<SubscriptionResponse> subscribeUser(@PathVariable Integer userId, @PathVariable String plan, @PathVariable Integer months){
		SubscriptionResponse savedSubscription = this.subscriptionService.createSubscription(userId, plan,months);
		return new ResponseEntity<SubscriptionResponse>(new SubscriptionResponse(savedSubscription.getMsg(),savedSubscription.getSuccess()),HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@GetMapping("/find/{userId}")
	public ResponseEntity<SubscriptionDto> findPlanByUserId(@PathVariable Integer userId){
		SubscriptionDto subscribedPlan = this.subscriptionService.getPlanByUserId(userId);
		//if(subscribedPlan==null)	
			
		return new ResponseEntity<SubscriptionDto>(subscribedPlan,HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@PutMapping("/update/plan/{plan}/user/{userId}")
	public ResponseEntity<SubscriptionDto> updatePlan(@PathVariable String plan, @PathVariable Integer userId){
		SubscriptionDto subscribedPlan = this.subscriptionService.updatePlanByUserId(plan, userId);
		return new ResponseEntity<SubscriptionDto>(subscribedPlan,HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@PutMapping("/extend/user/{userId}/months/{months}")
	public ResponseEntity<SubscriptionResponse> extendPlan(@PathVariable Integer userId, @PathVariable Integer months){
		SubscriptionResponse savedSubscription = this.subscriptionService.extendPlan(userId, months);
		return new ResponseEntity<SubscriptionResponse>(new SubscriptionResponse(savedSubscription.getMsg(),savedSubscription.getSuccess()),HttpStatus.OK);
	}
	@CrossOrigin(origins = "http://localhost:3000")
	@DeleteMapping("/delete/{userId}")
	public ResponseEntity<UserDto> deletePlanByUser(@PathVariable Integer userId){
		UserDto user = this.subscriptionService.deletePlanByUserId(userId);
		return new ResponseEntity<UserDto>(user,HttpStatus.OK); 
	}
	
}
