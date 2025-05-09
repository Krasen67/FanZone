package fontys.sem3.fanzone.configuration;

import fontys.sem3.fanzone.configuration.security.JwtAuthenticationFilter;
import fontys.sem3.fanzone.configuration.security.JwtTokenService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(jsr250Enabled = true)
public class SecurityConfig  extends WebSecurityConfigurerAdapter {
    private final JwtTokenService jwtTokenService;

    public SecurityConfig(JwtTokenService jwtTokenService) {
        this.jwtTokenService = jwtTokenService;
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.addFilterBefore(new JwtAuthenticationFilter(jwtTokenService), UsernamePasswordAuthenticationFilter.class);

        http.csrf().disable()
                .authorizeRequests()
                .antMatchers("/**").permitAll() // Allow all requests (for now)
                .anyRequest().permitAll() // Allow all other requests
//                .antMatchers("/auth/login", "/auth/register").permitAll() // Permit public access to login and registration
//                .anyRequest().authenticated() // Require authentication for all other requests
                .and()
                .formLogin().disable()
                .httpBasic().disable();
    }

    @Override
    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            // Retrieve the user from the database using the username (replace this with your own logic)
            // If the user is not found, throw a UsernameNotFoundException
            throw new UsernameNotFoundException("User not found: " + username);
        };
    }
}
