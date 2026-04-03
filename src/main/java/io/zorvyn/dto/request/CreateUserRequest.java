package io.zorvyn.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateUserRequest {
	
	@NotBlank(message= "Name is required")
	private String name;
	
	@NotBlank(message= "Email is required")
	@Email(message="Invalid email format")
	private String email;
	
	@NotBlank(message= "password is required")
	@Size(min=8 , message = "password must be at least 8 characters")
	private String password;
}
