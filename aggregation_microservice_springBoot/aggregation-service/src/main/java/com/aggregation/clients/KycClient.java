package com.aggregation.clients;

import java.util.List;
import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import com.aggregation.dto.KycResponseDto;
import com.aggregation.dto.UserProfileResponse;
import com.aggregation.dto.documentResponseDto;



@FeignClient(
        name = "user-profile-service",
        url = "${user.profile.service.url}"
)

public interface KycClient {
	@GetMapping("/api/kyc/admin/user/{userId}/status")
	   KycResponseDto getKycByUserId(
	            @RequestHeader("Authorization") String token,
	            @PathVariable UUID userId
	    );
	    
	
    @GetMapping("/api/profile/admin/{userId}")
    UserProfileResponse getUserProfile(
        @RequestHeader("Authorization") String token,
        @PathVariable UUID userId
    );
    
    @GetMapping("/api/kyc/admin/user/documents/{userId}")
    List<documentResponseDto> getKycDocumentsByUserId(  @RequestHeader("Authorization") String token,
            @PathVariable UUID userId);
}
