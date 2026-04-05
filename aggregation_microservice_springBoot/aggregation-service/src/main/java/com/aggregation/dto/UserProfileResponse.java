package com.aggregation.dto;

import java.util.UUID;

import lombok.Data;

@Data
public class UserProfileResponse {
    private UUID userId;

    private String email;

    private String fullName;
    
    private String phoneNo;
}
