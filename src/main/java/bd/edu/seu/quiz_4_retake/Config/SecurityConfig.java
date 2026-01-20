package bd.edu.seu.quiz_4_retake.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{

//        httpSecurity.csrf(csrf -> csrf.disable())
//                .authorizeHttpRequests(auth->
//                auth.requestMatchers("/api/orders/**").permitAll()
//                 //       .requestMatchers("/api/orders/add","/api/orders/update/","api/orders/delete/").hasRole("ADMIN")
//                        .anyRequest().permitAll()
//                );




        return httpSecurity.build();
    }
}
