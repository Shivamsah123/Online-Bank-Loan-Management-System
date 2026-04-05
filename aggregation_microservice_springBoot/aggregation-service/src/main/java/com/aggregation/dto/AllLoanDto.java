package com.aggregation.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.aggregation.Enum.LoanStatus;
import com.aggregation.Enum.LoanType;

import lombok.Data;


@Data
public class AllLoanDto {
	private Long loanId;
	private UUID userId; // OPTIONAL
	private LoanType loanType;
	private Double loanAmount;
	private LoanStatus loanStatus;
	private LocalDateTime appliedAt;
}
