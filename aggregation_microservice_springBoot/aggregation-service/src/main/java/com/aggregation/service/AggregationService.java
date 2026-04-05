package com.aggregation.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.aggregation.dto.AllLoanReponseDto;
import com.aggregation.dto.CustomerDashboardDTO;

public interface AggregationService {

	List<CustomerDashboardDTO> getDashboardCustomers(String token);

	List<AllLoanReponseDto> getAllLoans(String token);

}
