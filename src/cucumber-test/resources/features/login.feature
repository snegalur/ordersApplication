Feature: Login

  Scenario: ADMIN user logs in successfully
    Given the user exists with username "bgainsburgh12" and password "123456" and role "ADMIN"
    When the user logs in using "/v1/api/auth/login"
    Then the login should return a JWT token containing role "ADMIN"

  Scenario: USER logs in successfully
    Given the user exists with username "ggosdin10" and password "123456" and role "USER"
    When the user logs in using "/v1/api/auth/login"
    Then the login should return a JWT token containing role "USER"