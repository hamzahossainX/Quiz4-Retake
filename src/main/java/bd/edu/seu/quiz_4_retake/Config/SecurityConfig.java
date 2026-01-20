package bd.edu.seu.quiz_4_retake.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{

       httpSecurity
               .authorizeHttpRequests(auth->
               auth.requestMatchers("/api/orders/**").permitAll()
                    .requestMatchers("/api/orders/add","/api/orders/update/","api/orders/delete/").hasRole("ADMIN")
                        .anyRequest().permitAll()
                );




        return httpSecurity.build();
    }
}
