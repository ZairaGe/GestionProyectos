package com.margintracker.app;

import com.margintracker.app.config.AsyncSyncConfiguration;
import com.margintracker.app.config.DatabaseTestcontainer;
import com.margintracker.app.config.JacksonConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(
    classes = {
        MarginTrackerApp.class,
        JacksonConfiguration.class,
        AsyncSyncConfiguration.class,
        com.margintracker.app.config.JacksonHibernateConfiguration.class,
    }
)
@ImportTestcontainers(DatabaseTestcontainer.class)
public @interface IntegrationTest {}
