package com.aggregation.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.aggregation.Enum.LoanStatus;
import com.aggregation.Enum.LoanType;

import lombok.Data;

@Data
public class AllLoanReponseDto {
	private Long loanId;
	private String name;
	private LoanType loanType;
	private Double loanAmount;
	private LoanStatus loanStatus;
	private LocalDateTime appliedAt;
	private UUID userId;
}

