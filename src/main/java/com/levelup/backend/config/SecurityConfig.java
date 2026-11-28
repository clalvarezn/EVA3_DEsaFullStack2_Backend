package com.levelup.backend.config;

import com.levelup.backend.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod; import org.springframework.security.config.Customizer; import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer; import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain; import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean SecurityFilterChain securityFilterChain(HttpSecurity http,JwtAuthenticationFilter jwtFilter) throws Exception {
  return http.csrf(AbstractHttpConfigurer::disable).cors(Customizer.withDefaults())
   .sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
   .authorizeHttpRequests(auth->auth
    .requestMatchers("/api/auth/login","/api/auth/refresh","/api/auth/logout","/swagger-ui/**","/swagger-ui.html","/v3/api-docs/**","/actuator/health/**").permitAll()
    .requestMatchers(HttpMethod.GET,"/api/productos/**").permitAll()
    .requestMatchers(HttpMethod.GET,"/api/blogs/admin").hasRole("ADMIN")
    .requestMatchers(HttpMethod.GET,"/api/blogs","/api/blogs/*").permitAll()
    .requestMatchers("/api/blogs/**").hasRole("ADMIN")
    .requestMatchers("/api/auth/usuarios").hasRole("ADMIN")
    .requestMatchers("/api/productos/**").hasRole("ADMIN")
    .anyRequest().authenticated())
   .addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class).build();
 }
}
