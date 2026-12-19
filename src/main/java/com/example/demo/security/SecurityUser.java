package com.example.demo.security;

import java.util.Collection;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.demo.entity.User;


public class SecurityUser implements UserDetails {
	
	private final User user ;
	
	public SecurityUser() {
	   this.user=new User();
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		
		return user.getRoles()
				   .stream()
				   .map(u->new SimpleGrantedAuthority(u.getRoleName()))
				   .toList();
	}

	@Override
	public @Nullable String getPassword() {
		
		return user.getPassword();
	}

	@Override
	public String getUsername() {
		
		return user.getUsername();
	}

}
