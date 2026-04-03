package io.zorvyn.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import io.zorvyn.entity.Role;
import io.zorvyn.entity.User;

public interface UserRepository extends JpaRepository<User ,Long> {
	
	Optional<User> findByEmail(String email);
	
	boolean existsByEmail(String email);
	
	List<User> findByRole(Role role);
	
	List<User> findByActiveTrue();
	
	Optional<User> findByEmailIgnoreCase(String email);

}
