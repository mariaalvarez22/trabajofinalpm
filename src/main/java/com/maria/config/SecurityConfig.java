package com.maria.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	    http
	        .csrf(csrf -> {
	            // Configuración de CSRF mantenida según tu código original
	        })
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/css/**", "/js/**", "/img/**", "/images/**", "/uploads/**").permitAll()
	            // Añadido "/contacto" aquí para que sea accesible por todos
	            .requestMatchers("/", "/index", "/registro", "/login", "/contacto").permitAll() 
	            .requestMatchers("/producto/{id}").permitAll()
	            .requestMatchers("/carrito/**").authenticated() 
	            .requestMatchers("/producto/admin/**").hasRole("ADMIN")
	            .anyRequest().authenticated()
	        )
	        .formLogin(login -> login
	            .loginPage("/login")
	            .defaultSuccessUrl("/", true)
	            .permitAll()
	        )
	        .logout(logout -> logout.logoutSuccessUrl("/").permitAll());

	    return http.build();
	}

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}