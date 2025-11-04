package io.github.codestring.aegis.config.security;

import io.github.codestring.aegis.application.domain.model.AegisUser;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
@Slf4j
public class AegisAuthenticationFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (!(authentication instanceof JwtAuthenticationToken jwtAuthToken)) {
            log.debug("No user logged in or not a JWT token.");
            filterChain.doFilter(request, response);
            return;
        }

        try {
            Object emailClaim = jwtAuthToken.getToken().getClaim("email");

            if (emailClaim != null) {
                String email = (String) emailClaim;
                Jwt jwt = ((JwtAuthenticationToken) authentication).getToken();
                log.debug("JWT token: {}", jwt);
                AegisUser user = AegisUser.builder().email(jwt.getClaimAsString("email"))
                        .givenName(jwt.getClaimAsString("given_name")).familyName(jwt.getClaimAsString("family_name"))
                        .username(jwt.getClaimAsString("preferred_username")).name(jwt.getClaimAsString("name"))
                        .emailVerified(jwt.getClaimAsBoolean("email_verified")).id(jwt.getClaimAsString("sub")).build();

                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        user,
                        jwtAuthToken.getCredentials(),
                        jwtAuthToken.getAuthorities()
                );
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                SecurityContextHolder.getContext().setAuthentication(authToken);

                log.debug("User context set for: {}", email);
            }
        } catch (Exception e) {
            log.error("Error loading user context: {}", e.getMessage());
        }

        filterChain.doFilter(request, response);
    }
}
