package com.codehues.pvsolution.payloads;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EffectiveIrradiance {
	private Double effIrradiance;
	private boolean success;
}
