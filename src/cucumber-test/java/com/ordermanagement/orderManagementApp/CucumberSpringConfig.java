package com.ordermanagement.orderManagementApp;

import io.cucumber.java.Before;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@CucumberContextConfiguration
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CucumberSpringConfig {

    public static String BASE_URL;
    public static String LOGIN_PATH;

    @Before
    public void loadProperties() throws IOException {
        Properties props = new Properties();
        try (InputStream is = getClass().getClassLoader()
                .getResourceAsStream("cucumber-app.properties")) {
            props.load(is);
        }

        BASE_URL = props.getProperty("api.baseUrl");
        LOGIN_PATH = props.getProperty("api.loginPath");
    }
}
