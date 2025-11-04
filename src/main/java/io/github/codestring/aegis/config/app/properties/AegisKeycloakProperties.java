package io.github.codestring.aegis.config.app.properties;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "aegis.keycloak")
@Getter
@Setter
public class AegisKeycloakProperties {
    /**
     * Keycloak server URL
     */
    private String serverUrl;

    /**
     * Realm name
     */
    private String realm;

    /**
     * Client ID for the application
     */
    private String clientId;

    /**
     * Client secret (optional, for confidential clients)
     */
    private String clientSecret;

    private String principalAttribute;

    /**
     * Admin client configuration
     */
    private Admin admin = new Admin();

    @Data
    public static class Admin {
        /**
         * Enable admin client
         */
        private boolean enabled = false;

        /**
         * Admin username
         */
        private String username;

        /**
         * Admin password
         */
        private String password;

        /**
         * Admin client ID (defaults to 'admin-cli')
         */
        private String clientId = "admin-cli";

        /**
         * Admin realm (defaults to 'master')
         */
        private String realm = "master";
    }
}
