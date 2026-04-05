package com.aggregation.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import com.aggregation.dto.UserDto;

@FeignClient(
        name = "auth-service",
        url = "${auth.service.url}"
)

public interface AuthClient {
	@GetMapping("/admin/getAllUsers")
	List<UserDto> getAllUsers( @RequestHeader("Authorization") String token);
}