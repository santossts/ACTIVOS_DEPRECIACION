package bo.gob.naabol.ifis.security;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Arrays;
import java.util.List;

@Configuration
public class SecurityConfig {

    private static final List<String> ALLOWED_IPS = Arrays.asList(
            "10.100.12.55", "10.5.4.163", "10.5.4.57", "10.5.4.6",
            "10.5.4.84", //nuev servidor
            "127.0.0.1", "0:0:0:0:0:0:0:1"  // localhost IPv4 e IPv6 (útil para pruebas)
    );

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(authz -> authz
                        // 1. Preflight CORS siempre permitido (debe ir PRIMERO)
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // 2. Restricción por IP para depreciacion
                        .requestMatchers("/depreciacion/**").access((authentication, context) -> {
                            HttpServletRequest request = context.getRequest();

                            // Soporta proxy / nginx mediante X-Forwarded-For
                            String ip = request.getHeader("X-Forwarded-For");
                            if (ip == null || ip.isBlank()) {
                                ip = request.getRemoteAddr();
                            } else {
                                ip = ip.split(",")[0].trim();
                            }

                            boolean granted = ALLOWED_IPS.contains(ip);
                            System.out.println(">>> /depreciacion | IP detectada: " + ip + " | permitido: " + granted);

                            return new AuthorizationDecision(granted);
                        })

                        // 3. Resto de rutas libres
                        .anyRequest().permitAll()
                );

        return http.build();
    }
}
