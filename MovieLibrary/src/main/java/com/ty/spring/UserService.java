package com.ty.spring;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.User;

@Service
public class UserService implements UserDetailsService{
	
	@Autowired
	private UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
		com.ty.spring.User applicationUser = userRepository.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found with username:"+ username));
				GrantedAuthority authority = new SimpleGrantedAuthority(applicationUser.getRole());
				return new User(
						applicationUser.getUsername(),
						applicationUser.getPassword(),
						Collections.singleton(authority)
						);
	}
	public com.ty.spring.User saveUser(com.ty.spring.User user){
		return userRepository.save(user);
	}

}
