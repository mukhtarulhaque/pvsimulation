package com.codehues.pvsolution;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;

import com.codehues.pvsolution.utils.YearAndMonth;

@SpringBootApplication(exclude= {SecurityAutoConfiguration.class})
public class PvsolutionApplication {
	public static void main(String[] args) {
		SpringApplication.run(PvsolutionApplication.class, args);
	}
    @Bean
    ModelMapper modelMapper() {
		return new ModelMapper();
	}
    @Bean
    YearAndMonth yearAndMonth() {
    	return new YearAndMonth();
    }
}
 