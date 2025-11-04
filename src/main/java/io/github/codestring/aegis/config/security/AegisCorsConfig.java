package io.github.codestring.aegis.config.security;

import io.github.codestring.aegis.config.app.managers.AllowedHostManager;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@RequiredArgsConstructor
@Component
public class AegisCorsConfig {

    private AllowedHostManager hostManager;

    @Bean
    WebMvcConfigurer corsConfigurer(){

        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins(hostManager.getAllowedPaths())
                        .allowedMethods(hostManager.getAllowedMethods())
                        .allowedHeaders("*")
                        .exposedHeaders("*").allowCredentials(true);
            }};
    }
}
