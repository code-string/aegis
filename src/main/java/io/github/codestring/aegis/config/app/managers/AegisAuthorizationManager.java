package io.github.codestring.aegis.config.app.managers;


import io.github.codestring.aegis.common.ErrorMessage;
import io.github.codestring.aegis.config.app.properties.AegisKeycloakProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimNames;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
@Slf4j
@RequiredArgsConstructor
public class AegisAuthorizationManager implements Converter<Jwt, AbstractAuthenticationToken> {

    private final AegisKeycloakProperties properties;

    private final AegisAuthClaimManager authClaimManager;

    private static final JwtGrantedAuthoritiesConverter jwtGrantedAuthoritiesConverter
            = new JwtGrantedAuthoritiesConverter();

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        try {
            log.info("Converting Jwt =============>>>>>>> {}", jwt);
            Collection<GrantedAuthority> authorities =
                    Stream.concat(jwtGrantedAuthoritiesConverter.convert(jwt)
                                    .stream(), authClaimManager.extractResourceRoles(jwt).stream())
                            .collect(Collectors.toSet());
            String claimName = properties.getPrincipalAttribute() == null ? JwtClaimNames.SUB : properties.getPrincipalAttribute();
            return new JwtAuthenticationToken(jwt, authorities, jwt.getClaim(claimName));
        }catch (Exception e) {
            log.error(e.getMessage());
            throw new AuthenticationCredentialsNotFoundException(ErrorMessage.INVALID_TOKEN);
        }
    }
}
