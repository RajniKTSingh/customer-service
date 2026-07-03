package com.example.demo.dto.application.response;

import com.example.demo.kyc.KycStatus;

import lombok.Data;

@Data
public class CustomerResponse {
	
	private long id;
	private String name;
	private String email;
	private String city;
	private KycStatus kycStatus;
	private String servedBy;

}
