package com.example.demo.kyc;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public class KycRequest {
	
	private Long customerId;
	private String aadharNumber;
	private String panNumber;

}
