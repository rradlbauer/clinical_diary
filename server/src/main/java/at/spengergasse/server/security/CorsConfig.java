package at.spengergasse.server.security;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Gilt für alle Endpunkte
                .allowedOriginPatterns("http://localhost:5500") // live server
                .allowedMethods("*") // Erlaubt GET, POST, PUT, DELETE, OPTIONS, etc.
                .allowedHeaders("*") // Erlaubt alle Header
                .allowCredentials(true); // Erlaubt Cookies / Auth-Header (optional)
    }
}
