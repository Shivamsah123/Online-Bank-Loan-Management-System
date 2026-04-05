package com.aggregation.clients;

import java.util.List;
import java.util.UUID;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import  com.aggregation.dto.ActiveLoanReportDTO;
import com.aggregation.dto.AllLoanDto;

@FeignClient(
        name = "loan-service",
        url = "${loan.service.url}"
)
public interface LoanClient {
	@GetMapping("/loan/reports/user/{userId}/active")
	List<ActiveLoanReportDTO> getActiveLoans(  @RequestHeader("Authorization") String token,@PathVariable UUID userId);
	
	@GetMapping("/loan/all")
	List<AllLoanDto> getAllLoans(@RequestHeader("Authorization") String token);
}
