package com.levelup.backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "app.jwt.secret=prueba-local-no-usar-en-produccion-32-caracteres")
class BackendApplicationTests {

    @Test
    void contextLoads() {
    }
}
