package tn.esprit.backend.config;

import org.junit.jupiter.api.Test;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class CorsConfigTest {

    @Test
    void addCorsMappings_shouldRegisterMapping() {
        assertDoesNotThrow(() -> new CorsConfig().addCorsMappings(new CorsRegistry()));
    }
}
