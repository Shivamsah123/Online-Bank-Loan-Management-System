package com.aggregation.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aggregation.dto.CustomerDashboardDTO;
import com.aggregation.dto.AllLoanReponseDto;
import com.aggregation.service.AggregationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin/customers/")
@RequiredArgsConstructor
public class AgrregationControllers {
	
	private final AggregationService aggregationService;
	
	@GetMapping
	public ResponseEntity<List<CustomerDashboardDTO>> getCustomers(@RequestHeader("Authorization") String token) {
	return ResponseEntity.ok(aggregationService.getDashboardCustomers(token));
	}
	
	@GetMapping("/loans")
	public ResponseEntity<?> getAllLoans(@RequestHeader("Authorization") String token){
		try {
			return ResponseEntity.ok(aggregationService.getAllLoans(token));
		}
		catch(Exception e){
			List<AllLoanReponseDto> loans = new ArrayList<>();
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(loans);
		}
	}
}
