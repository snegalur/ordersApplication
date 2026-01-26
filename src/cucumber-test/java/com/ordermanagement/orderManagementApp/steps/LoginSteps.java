package com.ordermanagement.orderManagementApp.steps;

import com.ordermanagement.orderManagementApp.CucumberSpringConfig;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;


public class LoginSteps {

    private String username;
    private String password;
    private String role;
    private Response response;

    @Given("^the user exists with username \"([^\"]*)\" and password \"([^\"]*)\" and role \"([^\"]*)\"$")
    public void the_user_exists_with_username_and_password_and_role(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;

        // You need to create user in DB with role
        // If you have UserRepository, do it here
        // For now, we assume the user already exists in DB
    }

    @When("^the user logs in using \"([^\"]*)\"$")
    public void the_user_logs_in_using(String url) {
        response = RestAssured.given()
                .contentType("application/json")
                .body("{\"username\":\"" + username + "\", \"password\":\"" + password + "\"}")
                .post(CucumberSpringConfig.BASE_URL + CucumberSpringConfig.LOGIN_PATH);
    }

    @Then("^the login should return a JWT token containing role \"([^\"]*)\"$")
    public void the_login_should_return_a_jwt_token_containing_role(String expectedRole) {
        Assertions.assertEquals(200, response.getStatusCode());

        String token = response.jsonPath().getString("token");
        Assertions.assertNotNull(token);

        // JWT contains 3 parts
        Assertions.assertEquals(3, token.split("\\.").length);

        // Decode payload to verify role
        String[] parts = token.split("\\.");
        String payload = new String(java.util.Base64.getUrlDecoder().decode(parts[1]));
        Assertions.assertTrue(payload.contains(expectedRole));
    }
}