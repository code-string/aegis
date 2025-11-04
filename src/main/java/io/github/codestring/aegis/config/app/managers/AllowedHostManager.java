package io.github.codestring.aegis.config.app.managers;

import io.github.codestring.aegis.config.app.properties.AegisAllowedHostsProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AllowedHostManager {

    private final AegisAllowedHostsProperties properties;

    String[] methods = {"GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"};

    public String[] getAllowedPaths(){
        return properties.getHosts();
    }

    public String[] getAllowedMethods(){
        if(properties.getMethods().length == 0){
            return methods;
        }
        return properties.getMethods();
    }
}
