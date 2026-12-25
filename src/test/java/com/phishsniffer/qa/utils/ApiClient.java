package com.phishsniffer.qa.utils;

import io.restassured.http.ContentType;

import java.util.Map;

import static io.restassured.RestAssured.given;

public final class ApiClient {

    private ApiClient() {
    }

    public static int registerUser(String baseUrl, String username, String email, String password) {
        return given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .body(Map.of("username", username, "email", email, "password", password))
            .when()
                .post("/auth/register")
                .statusCode();
    }
}
