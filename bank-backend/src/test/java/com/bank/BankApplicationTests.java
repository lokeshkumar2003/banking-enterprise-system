package com.bank;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

// ponytail: full context load requires a running PostgreSQL (docker-compose up).
// Excluded from default unit test run via maven-surefire excludedGroups.
@Tag("integration")
@SpringBootTest
@ActiveProfiles("test")
class BankApplicationTests {

    @Test
    void contextLoads() {
    }
}
