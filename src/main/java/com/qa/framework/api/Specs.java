package com.qa.framework.api;

import com.qa.framework.config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public final class Specs {

    private Specs() {
    }

    public static RequestSpecification plain() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("baseUrl"))
                .log(LogDetail.URI)
                .build();
    }

    public static RequestSpecification json() {
        return new RequestSpecBuilder()
                .addRequestSpecification(plain())
                .setContentType(ContentType.JSON)
                .build();
    }

    public static ResponseSpecification status(int code) {
        return new ResponseSpecBuilder()
                .expectStatusCode(code)
                .expectContentType(ContentType.JSON)
                .build();
    }
}
