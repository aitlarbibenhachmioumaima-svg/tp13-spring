package ma.ens.security.oauth2_client.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/").permitAll() // La page d'accueil est libre
                        .anyRequest().authenticated()      // Tout le reste demande une connexion
                )
                .oauth2Login(Customizer.withDefaults()) // Active OAuth2 (Google/Keycloak)
                .build();
    }
}