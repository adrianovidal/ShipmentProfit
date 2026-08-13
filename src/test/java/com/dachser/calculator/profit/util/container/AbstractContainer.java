package com.dachser.calculator.profit.util.container;

import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

public abstract class AbstractContainer {

    static {
        PostgresTestContainer.getInstance().start();
    }

    @DynamicPropertySource
    static void setProperties(DynamicPropertyRegistry registry) {

        PostgresTestContainer postgresTestContainer = PostgresTestContainer.getInstance();

        registry.add("spring.datasource.url", postgresTestContainer::getJdbcUrl);
        registry.add("spring.datasource.username", postgresTestContainer::getUsername);
        registry.add("spring.datasource.password", postgresTestContainer::getPassword);
        // Ensure Spring uses the Postgres driver and dialect when running tests
        registry.add("spring.datasource.driver-class-name", () -> "org.postgresql.Driver");
        registry.add("spring.jpa.database-platform", () -> "org.hibernate.dialect.PostgreSQLDialect");
        // Use validate so Hibernate validates schema created by Flyway
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "validate");
    }

}
