package com.aggregation.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.aggregation.Enum.AccountStatus;
import com.aggregation.clients.AccountClient;
import com.aggregation.clients.AuthClient;
import com.aggregation.clients.KycClient;
import com.aggregation.clients.LoanClient;
import com.aggregation.dto.AccountStatusReponseDto;
import com.aggregation.dto.ActiveLoanReportDTO;
import com.aggregation.dto.AllLoanDto;
import com.aggregation.dto.AllLoanReponseDto;
import com.aggregation.dto.CustomerDashboardDTO;
import com.aggregation.dto.KycResponseDto;
import com.aggregation.dto.UserDto;
import com.aggregation.dto.UserProfileResponse;
import com.aggregation.dto.documentResponseDto;

import feign.FeignException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AggregationServiceImpl implements AggregationService {

    private final KycClient kycClient;
    private final AccountClient accountClient;
    private final LoanClient loanClient;
    private final AuthClient authClient;

    @Override
    public List<CustomerDashboardDTO> getDashboardCustomers(String token) {

        List<UserDto> users = authClient.getAllUsers(token);
        List<CustomerDashboardDTO> dashboards = new ArrayList<>();

        for (UserDto user : users) {

            CustomerDashboardDTO dto = new CustomerDashboardDTO();
            dto.setName(user.getName());
            dto.setCustomerId(user.getId());
            dto.setRiskLevel("LOW"); // default
            dto.setLastActivity(LocalDateTime.now());

            // ---------------- ACCOUNT STATUS ----------------
            try {
                AccountStatusReponseDto account =
                        accountClient.getAccountStatus(token, user.getId());
                dto.setAccountStatus(account.getAccountStatus());
                
            } catch (FeignException.NotFound ex) {
                dto.setAccountStatus(AccountStatus.NOT_CREATED);
            } catch (Exception ex) {
           
                dto.setAccountStatus(AccountStatus.NOT_CREATED);
            }


            // ---------------- KYC STATUS ----------------
            try {
                KycResponseDto kyc =
                        kycClient.getKycByUserId(token, user.getId());
                dto.setKycStatus(kyc.getStatus());
                dto.setKycId(kyc.getKycId());
                UserProfileResponse profile = kycClient.getUserProfile(token, user.getId());
                dto.setEmail(profile.getEmail());
                dto.setPhoneNo(profile.getPhoneNo());
                
                List<documentResponseDto> docs = kycClient.getKycDocumentsByUserId(token,user.getId());
                dto.setDcoumentType(docs.stream().map(documentResponseDto::getDocumentType).toList());
               
            } catch (FeignException.NotFound e) {
                dto.setKycStatus(4);
            
            }

            // ---------------- ACTIVE LOANS ----------------
            try {
                List<ActiveLoanReportDTO> loans =
                        loanClient.getActiveLoans(token, user.getId());
                dto.setTotalLoans(loans != null ? loans.size() : 0);
            } catch (FeignException.NotFound e) {
                dto.setTotalLoans(0);
            }

            dashboards.add(dto);
        }

        return dashboards;
    }

	@Override
	public List<AllLoanReponseDto> getAllLoans(String token) {
		List<AllLoanDto> loans = loanClient.getAllLoans(token);
		List<AllLoanReponseDto> res = new ArrayList<>();
		for(AllLoanDto loan:loans) {
			AllLoanReponseDto dto = new AllLoanReponseDto();
			dto.setAppliedAt(loan.getAppliedAt());
			dto.setLoanAmount(loan.getLoanAmount());
			dto.setLoanId(loan.getLoanId());
			dto.setLoanStatus(loan.getLoanStatus());
			dto.setLoanType(loan.getLoanType());
			dto.setUserId(loan.getUserId());
			 try {
	                UserProfileResponse profile = kycClient.getUserProfile(token, loan.getUserId());
	               dto.setName(profile.getFullName());
	            } catch (FeignException.NotFound e) {
	               
	            }
			 
			 res.add(dto);
			
		}
			
		return res;
	}
}
