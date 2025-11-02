package app.configuration;

import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // desativa CSRF (útil para APIs REST)
                .authorizeHttpRequests(auth -> auth
                        // libera recursos estáticos (css, js, imagens, sons, etc.)
                        .requestMatchers(PathRequest.toStaticResources().atCommonLocations()).permitAll()

                        // libera a pasta "misterios" inteira — ex: /misterios/1/pistas/gato.mp3
                        .requestMatchers("/misterios/**").permitAll()

                        // permite todo o restante (ex: endpoints do backend)
                        .anyRequest().permitAll()
                );

        return http.build();
    }
}
