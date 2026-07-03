package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.kyc.KycRequest;
import com.example.demo.kyc.KycResponse;

@FeignClient(name = "KYC-SERVICE")
public interface KycFeignClient {

	@PostMapping("/kyc/verify")
    KycResponse verifyKyc(@RequestBody KycRequest request);

}
