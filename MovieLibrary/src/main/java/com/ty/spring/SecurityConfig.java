package com.ty.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod; // Required import for method-specific restriction
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
		.authorizeHttpRequests(authorize ->authorize
				// 1. Public Access: Allow static resources
				.requestMatchers("/css/**","/js/**","/images/**").permitAll()
                
				// 2. Public Access (Read-Only/Login/Registration): 
                //    - Homepage, Movie List (Read access), API (Read access), Registration
                //    - CRITICAL: REMOVE "/movies/new" from this public block.
				.requestMatchers("/", "/movies", "/api/**", "/register").permitAll()
                
				// 3. Admin Access (Write/Modify CRUD): 
                //    - Restrict the GET request for the New Form, Edit Form, and Delete Action to ADMINs.
                //    - Note: This includes the URL for the new movie form: "/movies/new"
                .requestMatchers("/movies/new", "/movies/edit/**", "/movies/delete/**").hasRole("ADMIN")

                // 4. Admin Access (Save/Update CRITICAL): 
                //    - Restrict the POST request to /movies (which handles both CREATE and UPDATE) to ADMINs.
                .requestMatchers(HttpMethod.POST, "/movies").hasRole("ADMIN")

                // 5. Authenticated Access: All other URLs require a logged-in user.
                //    - This ensures users must be logged in to access anything beyond the public/registration URLs.
				.anyRequest().authenticated()
		)
		.formLogin(form->form
				.loginPage("/login")
				.loginProcessingUrl("/login")
                .defaultSuccessUrl("/movies", true)
				.permitAll()
		)
		.logout(logout -> logout
				.logoutUrl("/logout") 
                .logoutSuccessUrl("/")
				.permitAll()
		);
		
		return http.build();
	}
}

