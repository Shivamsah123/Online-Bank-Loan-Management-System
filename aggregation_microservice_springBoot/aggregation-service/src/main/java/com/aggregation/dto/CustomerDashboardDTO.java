package com.aggregation.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.aggregation.Enum.AccountStatus;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CustomerDashboardDTO {
	private UUID customerId;
	private String name;
	private Integer kycStatus;
	private String riskLevel;
	private AccountStatus accountStatus;
	private Integer totalLoans;
	private LocalDateTime lastActivity;
	
	private  String phoneNo;
	private String email;
	private List<String> dcoumentType;
	private UUID kycId;
}
