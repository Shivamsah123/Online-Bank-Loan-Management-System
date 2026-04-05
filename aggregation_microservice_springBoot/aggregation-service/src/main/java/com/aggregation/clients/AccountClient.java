package com.aggregation.clients;

import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import com.aggregation.dto.AccountStatusReponseDto;



@FeignClient(
        name = "account-service",
        url = "${account.service.url}"
)

public interface AccountClient {
	@GetMapping("/account/status/{userId}")
	AccountStatusReponseDto getAccountStatus(@RequestHeader("Authorization") String token,@PathVariable UUID userId);
	
}
