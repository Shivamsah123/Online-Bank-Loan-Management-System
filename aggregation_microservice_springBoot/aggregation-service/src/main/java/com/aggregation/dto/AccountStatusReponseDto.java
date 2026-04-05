package com.aggregation.dto;
import com.aggregation.Enum.AccountStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Data
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor

public class AccountStatusReponseDto {
	private Long accountId;
	private AccountStatus accountStatus;

}
