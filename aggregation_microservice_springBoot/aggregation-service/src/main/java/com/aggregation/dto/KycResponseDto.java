package com.aggregation.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class KycResponseDto {
	    private String userId;
	    private Integer status; 
	    private UUID kycId;
}
