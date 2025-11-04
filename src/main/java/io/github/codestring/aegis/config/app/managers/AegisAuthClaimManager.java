package io.github.codestring.aegis.config.app.managers;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.Collection;

public interface AegisAuthClaimManager {

    Collection<? extends GrantedAuthority> extractResourceRoles(Jwt jwt);
}
