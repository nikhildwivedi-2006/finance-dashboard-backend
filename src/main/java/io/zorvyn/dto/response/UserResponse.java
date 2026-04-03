package io.zorvyn.dto.response;

import java.time.LocalDateTime;

import io.zorvyn.entity.Role;
import io.zorvyn.entity.User;
import lombok.Data;

@Data
public class UserResponse {

	private long id;
	private String name;
	private String email;
	private Role role;
	private boolean active;
	private LocalDateTime createdAt;

	public static UserResponse fromEntity(User user) {
		if (user == null)
			return null;

		UserResponse res = new UserResponse();

		res.setId(user.getId());
		res.setName(user.getName());

		res.setEmail(user.getEmail());
		res.setRole(user.getRole());
		res.setActive(user.isActive());
		res.setCreatedAt(user.getCreatedAt());
		return res;
	}

}
