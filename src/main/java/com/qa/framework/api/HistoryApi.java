package com.qa.framework.api;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public final class HistoryApi {

    private HistoryApi() {
    }

    public static Response list(String token) {
        return given().spec(Specs.plain()).auth().oauth2(token).get("/history/");
    }

    public static Response get(int scanId, String token) {
        return given().spec(Specs.plain()).auth().oauth2(token).get("/history/{id}", scanId);
    }

    public static Response delete(int scanId, String token) {
        return given().spec(Specs.plain()).auth().oauth2(token).delete("/history/{id}", scanId);
    }

    public static Response export(int scanId, String format, String token) {
        return given().spec(Specs.plain()).auth().oauth2(token).get("/export/{id}/{format}", scanId, format);
    }
}
