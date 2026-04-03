package io.zorvyn.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import io.zorvyn.dto.request.CreateUserRequest;
import io.zorvyn.dto.response.UserResponse;
import io.zorvyn.entity.Role;
import io.zorvyn.entity.User;
import io.zorvyn.exception.ResourceAlreadyExistsException;
import io.zorvyn.exception.ResourceNotFoundException;
import io.zorvyn.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	// 1. Create user
	public UserResponse createUser(CreateUserRequest req) {
		if (userRepository.existsByEmail(req.getEmail())) {
			throw new ResourceAlreadyExistsException("User already exists with email: " + req.getEmail());
		}
		User user = User.builder().name(req.getName()).email(req.getEmail())
				.password(passwordEncoder.encode(req.getPassword())).role(Role.VIEWER) // default role
				.active(true).build();
		userRepository.save(user);
		return UserResponse.fromEntity(user);
	}

	// 2. Get all users
	public List<UserResponse> getAllUsers() {
		return userRepository.findAll().stream().map(UserResponse::fromEntity).collect(Collectors.toList());
	}

	// 3. Get user by ID
	public UserResponse getUserById(Long id) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
		return UserResponse.fromEntity(user);
	}

	// 4.Get users by role
	public List<UserResponse> getUsersByRole(Role role) {
		return userRepository.findByRole(role).stream().map(UserResponse::fromEntity).collect(Collectors.toList());
	}

	// 5. Update user status (active/inactive)
	public UserResponse updateUserStatus(Long id, boolean active) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
		user.setActive(active);
		userRepository.save(user);
		return UserResponse.fromEntity(user);
	}

	// 6. Update user role
	public UserResponse updateUserRole(Long id, Role role) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
		user.setRole(role);
		userRepository.save(user);
		return UserResponse.fromEntity(user);
	}

	// 7. Delete user
	public void deleteUser(Long id) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
		userRepository.delete(user);
	}
}