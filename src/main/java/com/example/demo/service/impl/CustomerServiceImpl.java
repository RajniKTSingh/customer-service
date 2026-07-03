package com.example.demo.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.client.KycFeignClient;
import com.example.demo.contants.ErrorCode;
import com.example.demo.dto.application.request.CustomerRequest;
import com.example.demo.dto.application.response.CustomerResponse;
import com.example.demo.entity.Customer;
import com.example.demo.exception.BaseException;
import com.example.demo.kyc.KycRequest;
import com.example.demo.kyc.KycResponse;
import com.example.demo.mapper.CustomerMapper;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService{

	private final CustomerMapper mapper;
	private final CustomerRepository repo;
	private final KycFeignClient kycFeignClient;

	@Value("${spring.application.name}")
	private String applicationName;

	@Value("${server.port}")
	private String serverPort;

	public CustomerServiceImpl(CustomerMapper mapper,
			CustomerRepository repository, KycFeignClient client) {
		this.mapper = mapper;
		this.repo = repository;
		this.kycFeignClient = client;
	}

	public CustomerResponse createCustomer (CustomerRequest request) {

		repo.findByEmail(request.getEmail())
		.ifPresent(customer -> {
			throw new BaseException(ErrorCode.CUSTOMER_ALREADY_EXISTS,customer.getEmail(),HttpStatus.CONFLICT);
		}
				);
		
		Customer customer = repo.save(mapper.toEntity(request));
		KycRequest kycRequest = new KycRequest(customer.getId(),request.getAadharNumber(),request.getPanNumber());
		KycResponse kycResponse =
		        kycFeignClient.verifyKyc(kycRequest);
		customer.setKycStatus(kycResponse.getStatus());

		repo.save(customer);
		CustomerResponse response = mapper.toResponse(customer);
		response.setServedBy(applicationName + ":" + serverPort);

		return response;
	}

	@Override
	public CustomerResponse getCustomer(Long id) {

		Customer customer = repo.findById(id).orElseThrow(
				()-> new BaseException(ErrorCode.CUSTOMER_NOT_FOUND,id.toString(),HttpStatus.NOT_FOUND));

		CustomerResponse response = mapper.toResponse(customer);

		response.setServedBy(applicationName + ":" + serverPort);

		return response;	
	}

	@Override
	public CustomerResponse updateCustomer(CustomerRequest customer) {

		Customer existingCustomer = repo.findByEmail(customer.getEmail()).orElseThrow(
				()-> new BaseException(ErrorCode.CUSTOMER_NOT_FOUND, customer.getEmail(),HttpStatus.NOT_FOUND));
		existingCustomer.setName(customer.getName());
		existingCustomer.setCity(customer.getCity());
		
		CustomerResponse response = mapper.toResponse(repo.save(existingCustomer));
		response.setServedBy(applicationName + ":" + serverPort);

		return response;
	}

	@Override
	public void deleteCustomer(Long id) {
		Customer customer = repo.findById(id).orElseThrow(
				()-> new BaseException(ErrorCode.CUSTOMER_NOT_FOUND,id.toString(),HttpStatus.NOT_FOUND));
		repo.delete(customer);
	}

}


