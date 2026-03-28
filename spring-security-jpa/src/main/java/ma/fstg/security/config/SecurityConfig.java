package ma.fstg.security.config;

import ma.fstg.security.services.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    // L'encodeur BCrypt pour hacher les mots de passe
    // C'est ce qui rend les mots de passe sécurisés en base
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Le pont entre Spring Security et notre service personnalisé
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);  // Notre service qui charge les users
        provider.setPasswordEncoder(passwordEncoder());      // L'encodeur pour vérifier les mots de passe
        return provider;
    }

    // Les règles de sécurité : qui peut accéder à quoi
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Page de login et d'inscription : accessibles à tous
                        .requestMatchers("/login", "/register").permitAll()
                        // Zone admin : réservée aux admins
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        // Zone user : accessible aux users ET admins
                        .requestMatchers("/user/**").hasAnyRole("USER", "ADMIN")
                        // Tout le reste nécessite d'être connecté
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")                    // Notre page de connexion
                        .defaultSuccessUrl("/home", true)       // Redirection après succès
                        .failureUrl("/login?error=true")        // Redirection après échec
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true")
                        .permitAll()
                );
        return http.build();
    }
}