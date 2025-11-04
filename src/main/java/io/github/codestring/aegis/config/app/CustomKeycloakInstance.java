package io.github.codestring.aegis.config.app;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Getter
@Setter
@RequiredArgsConstructor
@Component
public class CustomKeycloakInstance {
    private String serverUrl;
    private String realm;
    private String clientId;
    private String password;
    private String username;
}
