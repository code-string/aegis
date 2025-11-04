package io.github.codestring.aegis.config.app.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "aegis.allowed")
@Getter
@Setter
public class AegisAllowedHostsProperties {
    private String[] hosts;
    private String[] methods;
}
