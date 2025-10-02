package com.codehues.pvsolution.payloads;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Data
@AllArgsConstructor
public class ResultResponse {
	private List<ResultTableDto> results;
	private String msg;
}
