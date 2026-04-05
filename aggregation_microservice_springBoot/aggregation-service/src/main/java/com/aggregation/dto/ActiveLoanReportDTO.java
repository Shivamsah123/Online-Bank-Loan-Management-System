package com.aggregation.dto;

import lombok.Data;

@Data
public class ActiveLoanReportDTO {
	   private Long loanId;
	    private Long accountId;
	    private Double loanAmount;
	    private Double emiAmount;
	    private Integer tenureMonths;
	    private Double remainingAmount;
}
