
package com.gujaratinews;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.sentry.Sentry;

@SpringBootApplication
public class GujaratiNewsPortalApplication {

    public static void main(String[] args) {

        // Initialize Sentry for error monitoring
        Sentry.init(options -> {
            String dsn = System.getenv("SENTRY_DSN");
            options.setDsn(dsn == null ? "" : dsn);
            options.setDebug(false);
        });

        // Send a test event to Sentry
        Sentry.captureMessage(
            "Gujarati News Portal Production Sentry Test"
        );

        // Start Spring Boot application
        SpringApplication.run(GujaratiNewsPortalApplication.class, args);
    }
}
