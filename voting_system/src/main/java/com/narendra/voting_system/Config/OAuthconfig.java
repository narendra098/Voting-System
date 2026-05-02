package com.narendra.voting_system.Config;

import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;

@Configuration
//@EnableMethodSecurity
public class OAuthconfig {

    // client id:

//    SecurityFilterChain security(HttpSecurity http) throws Exception{
//        http.authorizeHttpRequests(auth -> auth
//                .requestMatchers("/","/public/**").permitAll()
//                .anyRequest().authenticated())
//                .oauth2Login(Customizer.withDefaults())
//                .logout(logout -> logout.logoutSuccessUrl("/").invalidateHttpSession(true).deleteCookies("JSESSIONID").clearAuthentication(true))
//                .sessionManagement(session -> session.maximumSessions(1));
//        return http.build();
//    }
}
