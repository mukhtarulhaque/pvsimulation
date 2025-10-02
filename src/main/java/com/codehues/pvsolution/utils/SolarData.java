package com.codehues.pvsolution.utils;

import java.util.List;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class SolarData {
	private double lat;
    private double lon;
    private String date;
    private String interval;
    private String tz;
    private String sunrise;
    private String sunset;
    private List<IntervalData> intervals;
}
