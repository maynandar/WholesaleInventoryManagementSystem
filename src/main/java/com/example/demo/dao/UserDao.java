package com.example.demo.dao;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.User;

public interface UserDao extends JpaRepository<User, UUID> {
	
	@Query("""
			select u from User u where u.username=:username or u.email=u.username
			""")
	Optional<User>  findByUsernameorEmail(@Param ("username") String username);

}
