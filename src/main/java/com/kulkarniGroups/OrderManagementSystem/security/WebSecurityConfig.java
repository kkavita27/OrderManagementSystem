package com.kulkarniGroups.OrderManagementSystem.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@RequiredArgsConstructor
/*
 Why you use @Configuration

• Manual bean creation.
  You cannot put @Component on classes from external third-party libraries (like RestTemplate, ObjectMapper, or a database
   DataSource) because you don't own their source code. Instead, you create a @Configuration class and write methods
   annotated with @Bean to instantiate and configure those objects for Spring.
• Enforcing singleton scope via CGLIB proxies. Under the hood, Spring uses CGLIB to subclass @Configuration classes at runtime.
  When one @Bean method calls another @Bean method inside the same configuration class, Spring intercepts the call and
   returns the existing cached singleton bean rather than creating a brand-new instance.
• Centralized setup and modularity. It lets you group related configurations cleanly (such as SecurityConfig,
  DatabaseConfig, or SwaggerConfig). You can also combine it with @Profile or @Conditional annotations to load specific
  beans only in certain environments.
 */
public class WebSecurityConfig {

    private final PasswordEncoder passwordEncoder;


    //    @Bean
//    public SecurityFilterChain securityFilterChain (HttpSecurity httpSecurity) throws Exception {
//
//
////        It tells Spring Security:
////        - authorizeHttpRequests() → Configure authorization rules.
////                - anyRequest() → Apply the rule to every incoming request.
////                - authenticated() → Only allow authenticated users.
//
//                   httpSecurity.authorizeHttpRequests(auth -> auth
//                        .anyRequest().authenticated())
//                   .formLogin(Customizer.withDefaults()); // we have added this config at project level.
//
//           return httpSecurity.build();
//           /* The build() method finalizes your configuration and constructs the actual security object—most commonly a
//             SecurityFilterChain—from the rules you defined.
//            It comes from the SecurityBuilder interface, which implements the Builder design pattern.
//            You chain methods together to declare your rules (like CSRF settings, login pages, and endpoint permissions),
//            and build() compiles those instructions into a single runtime component that Spring can register as a bean.
//            */
//    }

        //defining rules
        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity)
                throws Exception {

            httpSecurity
                    .authorizeHttpRequests(auth -> auth
                            .requestMatchers(HttpMethod.GET, "/orders", "/orders/**").permitAll()
                            .requestMatchers("/createorder", "/updateorder/**", "/deleteorder/**")
                            .hasRole("ADMIN")
                            .anyRequest().authenticated()
                    )
                    .formLogin(Customizer.withDefaults());

            return httpSecurity.build();
        }

        //In memory users - DAO AuthenticationUser will call this method, which has in memory users.
        //Inn order to use the users details from db, commenting the below for now.
//        @Bean
        public UserDetailsService userDetailsService() {

            UserDetails admin = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("pass"))
                    .roles("ADMIN")
                    .build();

            UserDetails user = User.builder()
                    .username("user")
                    .password(passwordEncoder.encode("pass"))
                    .roles("USER")
                    .build();

            return new InMemoryUserDetailsManager(admin, user);
            //InMemoryUserDetailsManager - in build method. This method implements UserDetailsManager and internally calls loadUserByUsername method.
        }



}