package com.codehues.pvsolution.utils;

import java.util.HashMap;
import java.util.Map;

public class YearAndMonth {
	
	private final HashMap<Integer,String> monthMap= new HashMap<Integer,String>();
	public YearAndMonth(){
		monthMap.put(1,"January");
		monthMap.put(2,"February");
		monthMap.put(3,"March");
		monthMap.put(4,"April");
		monthMap.put(5,"May");
		monthMap.put(6,"June");
		monthMap.put(7,"July");
		monthMap.put(8,"August");
		monthMap.put(9,"September");
		monthMap.put(10,"October");
		monthMap.put(11,"November");
		monthMap.put(12,"December");
	}
	public String getMonth(int index) {
		return monthMap.get(index);
	}
	public Integer getIndex(String month) {
		return getKeyByValue(this.monthMap, month);
	}
	@SuppressWarnings("hiding")
	private <Integer, String> Integer getKeyByValue(HashMap<Integer, String> map, String value) {
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (entry.getValue().equals(value)) {
                return entry.getKey();
            }
        }
        return null; // Return null if no key is found for the given value
    }
}
