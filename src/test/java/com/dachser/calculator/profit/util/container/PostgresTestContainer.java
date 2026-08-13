package com.dachser.calculator.profit.util.container;

import org.testcontainers.postgresql.PostgreSQLContainer;

public class PostgresTestContainer extends PostgreSQLContainer {

    // Use modern Postgres image for tests
    private static final String IMAGE_VERSION = "postgres:15";
    private static PostgresTestContainer container;

    private PostgresTestContainer() {
        super(IMAGE_VERSION);
    }

    public static PostgresTestContainer getInstance() {
        if (container == null) {
            container = new PostgresTestContainer();
        }
        return container;
    }
}
