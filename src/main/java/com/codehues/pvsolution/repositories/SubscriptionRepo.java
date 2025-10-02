package com.codehues.pvsolution.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codehues.pvsolution.entities.Subscription;
import com.codehues.pvsolution.entities.User;

public interface SubscriptionRepo extends JpaRepository<Subscription, Integer> {
	Subscription findByUser(User user);
}
