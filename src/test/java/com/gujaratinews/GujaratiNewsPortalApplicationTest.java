
package com.gujaratinews;

import org.junit.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

import static org.junit.Assert.assertNotNull;

public class GujaratiNewsPortalApplicationTest {

    @Test
    public void testApplicationStarts() {

        SpringApplication application =
                new SpringApplication(GujaratiNewsPortalApplication.class);

        application.setDefaultProperties(
                java.util.Collections.singletonMap("server.port", "0")
        );

        ConfigurableApplicationContext context = application.run();

        assertNotNull(context);

        context.close();
    }
}
