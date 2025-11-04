package io.github.codestring.aegis.config.app.properties;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Component
@ConfigurationProperties(prefix = "aegis.whitelist")
@Getter
@Setter
public class AegisWhiteListProperties {

    private String[] paths;
}
