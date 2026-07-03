package com.example.demo.dto.application.request;



import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequest {
	
	@NotBlank(message = "Name is mandatory")
	@Size(min = 3, max = 50)
	private String name;
	
	@Email(message = "InvalidEmail")
	@NotBlank(message = "Email is mandatory")
	private String email;
	
	@NotBlank(message = "City is mandatory")
	private String city;

	@NotBlank(message = "aadhar number is mandatory")
	@Pattern(regexp = "\\d{12}", message = "Invalid Aadhar")
	private String aadharNumber;
	
	@NotBlank(message ="pan number is mandatory")
	@Pattern(regexp = "[A-Z]{5}[0-9]{4}[A-Z]{1}", message = "Invalid PAN")
	private String panNumber;
}
