package com.luv2.springboot.demo.mycoolapp.restsecurity.security;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration 
public class DemoSecurityConfig {

    //@Bean 
    //Enable this when you want to create the user in memory. Incase you want to use database then disable this and enable the below commented code.
    public InMemoryUserDetailsManager userDetailsManager() {
        UserDetails neil = User.builder()
                .username("neil")
                .password("{noop}password")
                .roles("ADMIN", "EMPLOYEE")
                .build();
        UserDetails tanu = User.builder()
                .username("tanu")
                .password("{noop}password")
                .roles("ADMIN", "MANAGER", "EMPLOYEE")
                .build();
        UserDetails deepak = User.builder()
                .username("deepak")
                .password("{noop}password")
                .roles("EMPLOYEE")
                .build();        
        return new InMemoryUserDetailsManager(neil, tanu, deepak);
    }

    //Enable this when you want users from DB and in pre-defined format of spring. 
    //Please refer schema user-database.sql file.
    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource) {
        //use this when you want users from DB and in pre-defined format of spring. 
        //return new JdbcUserDetailsManager(dataSource);

        //Use below code incase you want custom tables for user and roles.
        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);
        jdbcUserDetailsManager.setUsersByUsernameQuery("SELECT user_id, pw, active FROM members WHERE user_id=?");
        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery("SELECT user_id, role FROM roles WHERE user_id=?");
        return jdbcUserDetailsManager;
    } 



    //Incase you want to access methods and url based on user roles
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(configurer ->
                configurer
                        .requestMatchers(HttpMethod.GET, "/**").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.GET, "/api/employees/**").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.GET, "/api/employees/**").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.POST, "/api/employees/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.POST, "/api/employees/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.DELETE, "/api/employees/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/employees/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.POST, "/**").hasRole("EMPLOYEE")
                        
        );
        http.httpBasic(Customizer.withDefaults());
        http.csrf(csrf -> csrf.disable());

        return http.build();
    }   

}
