package com.example.demo.kyc;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public class KycResponse {

    private String requestId;

    private KycStatus status;

}
