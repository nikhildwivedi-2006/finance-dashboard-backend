package io.zorvyn.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequest {
	
	@NotBlank(message = " Email is required ")
	@Email(message = " Invalid email format ")
	private String email;
	
	@NotBlank(message = " password is required ")
	private String password;
}
