package io.github.codestring.aegis.config.app.providers;

import io.github.codestring.aegis.config.app.managers.AegisAuthClaimManager;
import io.github.codestring.aegis.config.app.properties.AegisKeycloakProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;


@RequiredArgsConstructor
@Slf4j
@Component
public class DefaultClaimProvider implements AegisAuthClaimManager {

    private final AegisKeycloakProperties properties;

    @Override
    public Collection<? extends GrantedAuthority> extractResourceRoles(Jwt jwt) {
        Map<String, Object> resourceAccess = jwt.getClaimAsMap("resource_access");
        Map<String, Object> resource;
        Collection<String> resourceRoles;
        log.info("Token client ================>>>>>>>>>>>>{}", properties.getClientId());
        if (resourceAccess == null
                || (resource = (Map<String, Object>) resourceAccess.get(properties.getClientId())) == null
                || (resourceRoles = (Collection<String>) resource.get("roles")) == null) {
            return Collections.emptySet();
        }
        return resourceRoles.stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toSet());
    }
}
