package io.github.codestring.aegis.config.app;


import io.github.codestring.aegis.config.app.properties.AegisKeycloakProperties;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Data
@ConditionalOnProperty(prefix = "aegis.keycloak.admin", name = "enabled", havingValue = "true")
public class KeycloakAdminConfig {

    private final AegisKeycloakProperties properties;

    @Bean
    public Keycloak keycloak() {
        return KeycloakBuilder.builder()
                .serverUrl(properties.getServerUrl())
                .realm(properties.getAdmin().getRealm())
                .clientId(properties.getAdmin().getClientId())
                .username(properties.getAdmin().getUsername())
                .password(properties.getAdmin().getPassword())
                .build();
    }

    @Bean
    public Keycloak keycloakClient(CustomKeycloakInstance instance) {
        return KeycloakBuilder.builder().username(instance.getUsername())
                .clientId(instance.getClientId()).password(instance.getPassword())
                .serverUrl(instance.getServerUrl())
                .realm(instance.getRealm())
                .build();
    }
}
