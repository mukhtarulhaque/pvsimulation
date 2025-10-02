package com.codehues.pvsolution.payloads;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionDto {
	private Integer id;
    private String plan; // "BASIC", "PREMIUM"
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean isActive;
    private UserDto user;
}
