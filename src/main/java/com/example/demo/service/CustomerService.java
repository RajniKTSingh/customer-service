package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.application.request.CustomerRequest;
import com.example.demo.dto.application.response.CustomerResponse;

import jakarta.validation.Valid;

@Service
public interface CustomerService {
	
	public CustomerResponse createCustomer (CustomerRequest request);

	public CustomerResponse getCustomer(Long id);

	public CustomerResponse updateCustomer(@Valid CustomerRequest customer);

	public void deleteCustomer(Long id);

}
