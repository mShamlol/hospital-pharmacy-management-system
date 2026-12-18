package com.hospital.pharmacy.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.hospital.pharmacy.service.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .authenticationProvider(authenticationProvider())
            .authorizeHttpRequests(auth -> auth

            	    // Public pages
            		.requestMatchers("/", "/login", "/style.css",
                            "/css/**", "/js/**", "/images/**").permitAll()

            	    // Staff management
            	    .requestMatchers("/staff/**").hasRole("ADMIN")

            	    // Patient management
            	    .requestMatchers("/patient/edit/**").hasRole("DOCTOR")
            	    .requestMatchers("/patient/**").hasAnyRole("ADMIN", "DOCTOR")

            	    // Medication management
            	    .requestMatchers("/medication/add", "/batch/add").hasRole("ADMIN")
            	    .requestMatchers("/medication", "/batch").hasAnyRole("ADMIN", "PHARMACIST")

            	    // Prescriptions
            	    .requestMatchers("/prescription-item/**").hasRole("DOCTOR")
					.requestMatchers("/prescription/**")
					.hasAnyRole("ADMIN", "DOCTOR", "PHARMACIST")

            	    // Dispensing
            	    .requestMatchers("/dispense/**")
            	    .hasRole("PHARMACIST")

            	    // Operation logs
            	    .requestMatchers("/logs")
            	    .hasAnyRole("ADMIN", "PHARMACIST")

            	    // Everything else requires authentication
            	    .anyRequest().authenticated()
            	)

            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/dashboard", true)
                .failureUrl("/login?error")
                .permitAll()
            )

            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }
}
