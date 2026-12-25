package com.qa.framework.api;

import java.io.File;
import java.util.Map;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import com.qa.framework.utils.TestData;
import static io.restassured.RestAssured.given;

public final class ScanApi {

    private ScanApi() {
    }

    public static Response uploadEml(String fileName, String token) {
        return withToken(token)
                .multiPart("file", new File(TestData.resourcePath(fileName)), "message/rfc822")
                .post("/scan/upload-eml");
    }

    public static Response uploadWithName(String uploadName, byte[] content) {
        return given().spec(Specs.plain())
                .multiPart("file", uploadName, content, "message/rfc822")
                .post("/scan/upload-eml");
    }

    public static Response scanUrl(String url) {
        return given().spec(Specs.json()).body(Map.of("url", url)).post("/scan/url");
    }

    public static Response scanEmailText(String rawEmail) {
        return given().spec(Specs.json()).body(Map.of("raw_email", rawEmail)).post("/scan/email");
    }

    private static RequestSpecification withToken(String token) {
        RequestSpecification request = given().spec(Specs.plain());
        return token == null ? request : request.auth().oauth2(token);
    }
}
