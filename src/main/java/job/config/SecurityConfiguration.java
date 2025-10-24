package job.config;

import static org.springframework.security.config.Customizer.withDefaults;

import job.security.AuthoritiesConstants;
import job.security.jwt.JWTAuthenticationFilter;
import job.web.filter.SpaWebFilter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.header.writers.ReferrerPolicyHeaderWriter;
import org.springframework.security.web.servlet.util.matcher.MvcRequestMatcher;
import org.springframework.web.servlet.handler.HandlerMappingIntrospector;
import tech.jhipster.config.JHipsterProperties;

@Configuration
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfiguration {

    private final JHipsterProperties jHipsterProperties;
    private final JWTAuthenticationFilter jwtFilter;

    public SecurityConfiguration(JHipsterProperties jHipsterProperties, JWTAuthenticationFilter jwtFilter) {
        this.jHipsterProperties = jHipsterProperties;
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, MvcRequestMatcher.Builder mvc) throws Exception {
        http
            .cors(withDefaults())
            .csrf(csrf -> csrf.disable())
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
            .addFilterAfter(new SpaWebFilter(), UsernamePasswordAuthenticationFilter.class)
            .headers(headers ->
                headers
                    .contentSecurityPolicy(csp -> csp.policyDirectives(jHipsterProperties.getSecurity().getContentSecurityPolicy()))
                    .frameOptions(frame -> frame.sameOrigin())
                    .referrerPolicy(referrer -> referrer.policy(ReferrerPolicyHeaderWriter.ReferrerPolicy.STRICT_ORIGIN_WHEN_CROSS_ORIGIN))
                    .permissionsPolicy(policy ->
                        policy.policy("camera=(), fullscreen=(self), geolocation=(), gyroscope=(), magnetometer=(), microphone=(), midi=(), payment=(), sync-xhr=()")
                    )
            )
            .authorizeHttpRequests(authz -> authz
                // Points d'accès publics
                .requestMatchers(mvc.pattern(HttpMethod.POST, "/api/candidat/auth/register")).permitAll()
                .requestMatchers(mvc.pattern(HttpMethod.POST, "/api/candidat/auth/login")).permitAll()
                .requestMatchers(mvc.pattern(HttpMethod.POST, "/api/entreprise/auth/register")).permitAll()
                .requestMatchers(mvc.pattern(HttpMethod.POST, "/api/entreprise/auth/login")).permitAll()
                .requestMatchers(mvc.pattern(HttpMethod.GET, "/api/domaines/**")).permitAll()
                .requestMatchers(mvc.pattern(HttpMethod.GET, "/api/secteurs/**")).permitAll()
                .requestMatchers(mvc.pattern(HttpMethod.GET, "/api/offres/**")).permitAll()
                .requestMatchers(mvc.pattern(HttpMethod.POST, "/api/offres/search")).permitAll()


                // Points d'accès d'authentification JHipster
                .requestMatchers(mvc.pattern(HttpMethod.POST, "/api/authenticate")).permitAll()
                .requestMatchers(mvc.pattern(HttpMethod.GET, "/api/authenticate")).permitAll()
                .requestMatchers(mvc.pattern("/api/register")).permitAll()
                .requestMatchers(mvc.pattern("/api/activate")).permitAll()
                .requestMatchers(mvc.pattern("/api/account/reset-password/init")).permitAll()
                .requestMatchers(mvc.pattern("/api/account/reset-password/finish")).permitAll()
                .requestMatchers(mvc.pattern("/api/account/reset-password/**")).permitAll()

                // Points d'accès réservés aux administrateurs
                .requestMatchers(mvc.pattern("/api/admin/**")).hasAuthority(AuthoritiesConstants.ADMIN)
                .requestMatchers(mvc.pattern("/swagger-ui/**")).hasAuthority(AuthoritiesConstants.ADMIN)
                .requestMatchers(mvc.pattern("/v3/api-docs/**")).hasAuthority(AuthoritiesConstants.ADMIN)
                .requestMatchers(mvc.pattern("/management/**")).hasAuthority(AuthoritiesConstants.ADMIN)

                // Accès API basé sur les rôles
                .requestMatchers(mvc.pattern("/api/candidats/**")).hasAuthority("ROLE_CANDIDAT")
                .requestMatchers(mvc.pattern("/api/entreprises/**")).hasAuthority("ROLE_ENTREPRISE")
                .requestMatchers(mvc.pattern("/api/domaines/**")).hasAnyAuthority("ROLE_ADMIN")
                .requestMatchers(mvc.pattern("/api/secteurs/**")).hasAnyAuthority("ROLE_ADMIN")
                .requestMatchers(mvc.pattern("/api/offres/**")).hasAnyAuthority("ROLE_ADMIN", "ROLE_ENTREPRISE")



                // Points d'accès publics de gestion (contrôles de santé)
                .requestMatchers(mvc.pattern("/management/health")).permitAll()
                .requestMatchers(mvc.pattern("/management/health/**")).permitAll()
                .requestMatchers(mvc.pattern("/management/info")).permitAll()
                .requestMatchers(mvc.pattern("/management/prometheus")).permitAll()

                // Ressources statiques pour le frontend Angular
                .requestMatchers(mvc.pattern("/index.html")).permitAll()
                .requestMatchers(mvc.pattern("/*.js")).permitAll()
                .requestMatchers(mvc.pattern("/*.txt")).permitAll()
                .requestMatchers(mvc.pattern("/*.json")).permitAll()
                .requestMatchers(mvc.pattern("/*.map")).permitAll()
                .requestMatchers(mvc.pattern("/*.css")).permitAll()
                .requestMatchers(mvc.pattern("/*.ico")).permitAll()
                .requestMatchers(mvc.pattern("/*.png")).permitAll()
                .requestMatchers(mvc.pattern("/*.svg")).permitAll()
                .requestMatchers(mvc.pattern("/*.webapp")).permitAll()
                .requestMatchers(mvc.pattern("/app/**")).permitAll()
                .requestMatchers(mvc.pattern("/i18n/**")).permitAll()
                .requestMatchers(mvc.pattern("/content/**")).permitAll()

                // Tous les autres points d'accès API nécessitent une authentification
                .requestMatchers(mvc.pattern("/api/**")).authenticated()

                // Par défaut : autoriser toutes les autres requêtes (pour le routage SPA)
                .anyRequest().permitAll()
            )
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .exceptionHandling(exceptions -> exceptions
                .authenticationEntryPoint(new org.springframework.security.web.authentication.Http403ForbiddenEntryPoint())
                .accessDeniedHandler(new org.springframework.security.web.access.AccessDeniedHandlerImpl())
            );

        return http.build();
    }

    @Bean
    public MvcRequestMatcher.Builder mvc(HandlerMappingIntrospector introspector) {
        return new MvcRequestMatcher.Builder(introspector);
    }
}
