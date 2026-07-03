package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.application.request.CustomerRequest;
import com.example.demo.dto.application.response.CustomerResponse;
import com.example.demo.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/customers")
public class CustomerController {
	
    private final CustomerService service;

    public CustomerController(CustomerService service){
        this.service = service;
    }
	
	@GetMapping("/{id}")
	public CustomerResponse getCustomer(@PathVariable Long id) {
		return service.getCustomer(id);
	}
	
	 @PostMapping
	 public CustomerResponse createCustomer(
	            @Valid @RequestBody CustomerRequest request){

	        return service.createCustomer(request);
	    }
	 
	 @PutMapping
	 public CustomerResponse updateCustomer(
			 @Valid @RequestBody CustomerRequest customer) {
		 
		 return service.updateCustomer(customer);
	 }
	 
	 @DeleteMapping("/{id}")
	 @ResponseStatus(HttpStatus.NO_CONTENT)
	 public void deleteCustomer (
			 @PathVariable Long id) {
		 
		 service.deleteCustomer(id);
	 }

}
