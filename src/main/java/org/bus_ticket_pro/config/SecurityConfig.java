package org.bus_ticket_pro.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config
    ) throws Exception {

        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)
            throws Exception {

        http

                .authorizeHttpRequests(auth -> auth

                        // PUBLIC
                        .requestMatchers(
                                "/",
                                "/home",
                                "/register",
                                "/login",
                                "/css/**",
                                "/js/**",
                                "/images/**"
                        ).permitAll()

                        // PASSENGER / STAFF / ADMIN
                        .requestMatchers(
                                "/search",
                                "/my-tickets",
                                "/ticket/**",
                                "/profile/**"
                        ).hasAnyRole(
                                "PASSENGER",
                                "STAFF",
                                "ADMIN"
                        )

                        // STAFF + ADMIN
                        .requestMatchers(
                                "/staff/**",
                                "/pending-tickets/**"
                        ).hasAnyRole(
                                "STAFF",
                                "ADMIN"
                        )

                        // ADMIN
                        .requestMatchers(
                                "/admin/**",
                                "/buses/**"
                        ).hasRole("ADMIN")

                        .anyRequest()
                        .authenticated()
                )

                .formLogin(form -> form

                        .loginPage("/login")

                        .loginProcessingUrl("/login")

                        .successHandler((request, response, authentication) -> {

                            boolean isAdmin = authentication
                                    .getAuthorities()
                                    .stream()
                                    .anyMatch(a ->
                                            a.getAuthority()
                                                    .equals("ROLE_ADMIN")
                                    );

                            boolean isStaff = authentication
                                    .getAuthorities()
                                    .stream()
                                    .anyMatch(a ->
                                            a.getAuthority()
                                                    .equals("ROLE_STAFF")
                                    );

                            if (isAdmin) {

                                response.sendRedirect(
                                        "/admin/dashboard"
                                );

                            } else if (isStaff) {

                                response.sendRedirect(
                                        "/staff/dashboard"
                                );

                            } else {

                                response.sendRedirect(
                                        "/home"
                                );
                            }

                        })

                        .failureUrl("/login?error=true")

                        .permitAll()
                )

                .logout(logout -> logout

                        .logoutUrl("/logout")

                        .logoutSuccessUrl("/login?logout")

                        .permitAll()
                )

                .csrf(csrf -> csrf.disable());

        return http.build();
    }
}