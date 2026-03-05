package com.cncem.gestion.config;   // ✅ MÊME package que ton fichier actuel

import com.cncem.gestion.security.CustomUserDetailsService;
import com.cncem.gestion.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity          // ✅ active @PreAuthorize dans les controllers
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;
    private final CustomUserDetailsService userDetailsService;

    // ✅ MÊME Bean qu'avant — aucun changement pour le reste du projet
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        // ✅ Ajoute cette ligne
                        .requestMatchers("/uploads/**").permitAll()

                        // ✅ Login public — pas besoin de token
                        .requestMatchers("/api/auth/**", "/encode").permitAll()

                        // ✅ ADMIN uniquement
                        .requestMatchers("/api/admin/**").hasRole("ADMINISTRATEUR_SYSTEME")

                        // ✅ Stagiaires — lecture
                        .requestMatchers("/api/stagiaires/**").hasAnyRole(
                                "ADMINISTRATEUR_SYSTEME", "BUREAU_SCOLARITE", "DOE", "DGE",
                                "COMMANDANT_CNCE", "COMMANDEMENT_PROMOTIONS", "DEM", "BEO", "BETEM"
                        )

                        // ✅ Notes
                        .requestMatchers("/api/notes/**").hasAnyRole(
                                "ADMINISTRATEUR_SYSTEME", "BUREAU_SCOLARITE", "DOE", "DGE",
                                "PROFESSEUR_GROUPE", "DEM", "BEO", "BETEM", "COMMANDANT_CNCE"
                        )

                        // ✅ Enseignants
                        .requestMatchers("/api/enseignants/**").hasAnyRole(
                                "ADMINISTRATEUR_SYSTEME", "DGE", "DOE", "DEM"
                        )

                        // ✅ Matières
                        .requestMatchers("/api/matieres/**").hasAnyRole(
                                "ADMINISTRATEUR_SYSTEME", "DGE", "DOE", "DEM", "BEO", "BETEM"
                        )

                        // ✅ Années scolaires
                        .requestMatchers("/api/annees-scolaires/**").hasAnyRole(
                                "ADMINISTRATEUR_SYSTEME", "DOE", "DGE"
                        )

                        // ✅ Promotions
                        .requestMatchers("/api/promotions/**").hasAnyRole(
                                "ADMINISTRATEUR_SYSTEME", "COMMANDEMENT_PROMOTIONS", "DOE", "DGE"
                        )

                        // ✅ Repos médicaux
                        .requestMatchers("/api/repos-medicaux/**").hasAnyRole(
                                "ADMINISTRATEUR_SYSTEME", "BUREAU_SCOLARITE", "COMMANDEMENT_PROMOTIONS"
                        )

                        // ✅ Emploi du temps
                        .requestMatchers("/api/emploi/**").hasAnyRole(
                                "ADMINISTRATEUR_SYSTEME", "DOE", "DGE", "DEM", "BEO", "BETEM",
                                "BUREAU_SCOLARITE", "PROFESSEUR_GROUPE", "STAGIAIRE"
                        )

                        // ✅ Tout le reste → authentifié
                        .anyRequest().authenticated()
                )
                // ✅ Pas de session HTTP — JWT suffit
                .sessionManagement(sess ->
                        sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:4200"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
            throws Exception {
        return config.getAuthenticationManager();
    }
}