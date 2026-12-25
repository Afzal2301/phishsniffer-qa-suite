package com.qa.framework.api;

import io.restassured.response.Response;
import com.qa.framework.models.LoginRequest;
import com.qa.framework.models.RegisterRequest;
import com.qa.framework.utils.TestData;
import static io.restassured.RestAssured.given;

public final class AuthApi {

    private AuthApi() {
    }

    public static Response register(String username, String email, String password) {
        return given().spec(Specs.json())
                .body(new RegisterRequest(username, email, password))
                .post("/auth/register");
    }

    public static Response login(String username, String password) {
        return given().spec(Specs.json())
                .body(new LoginRequest(username, password))
                .post("/auth/login");
    }

    public static Response me(String token) {
        return given().spec(Specs.plain()).auth().oauth2(token).get("/auth/me");
    }

    public static String createUser() {
        String username = TestData.uniqueUsername();
        register(username, TestData.emailFor(username), TestData.PASSWORD).then().spec(Specs.status(201));
        return username;
    }

    public static String createUserAndGetToken() {
        return login(createUser(), TestData.PASSWORD).then().spec(Specs.status(200)).extract().path("access_token");
    }
}
