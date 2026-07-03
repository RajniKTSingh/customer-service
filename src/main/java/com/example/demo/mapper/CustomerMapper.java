package com.example.demo.mapper;

import org.mapstruct.Mapper;

import com.example.demo.dto.application.request.CustomerRequest;
import com.example.demo.dto.application.response.CustomerResponse;
import com.example.demo.entity.Customer;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
	
	Customer toEntity(CustomerRequest customer);
	CustomerResponse toResponse(Customer customer);

}
