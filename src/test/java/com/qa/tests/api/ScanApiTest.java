package com.qa.tests.api;

import org.testng.annotations.Test;
import com.qa.base.SuiteSetup;
import com.qa.framework.api.ScanApi;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.equalTo;

public class ScanApiTest extends SuiteSetup {

    @Test(groups = {"smoke", "regression"}, description = "API-05: an .eml upload returns a well formed report")
    public void emlUploadReturnsReport() {
        ScanApi.uploadEml("sample-phish.eml", null)
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/scan-result.json"));
    }

    @Test(groups = {"regression"}, description = "API-06: indicators are pulled out of the email")
    public void emlUploadExtractsLink() {
        ScanApi.uploadEml("sample-phish.eml", null)
                .then()
                .statusCode(200)
                .body("iocs.value", hasItem("http://paypa1-secure-login.example.com/verify?id=48213"));
    }

    @Test(groups = {"regression"}, description = "API-07: a non .eml file is rejected")
    public void wrongFileTypeRejected() {
        ScanApi.uploadEml("not-an-email.txt", null)
                .then()
                .statusCode(400)
                .body("detail", equalTo("Only .eml files are accepted"));
    }

    @Test(groups = {"regression"}, description = "API-08: a URL scan returns a well formed report")
    public void urlScanReturnsReport() {
        ScanApi.scanUrl("https://example.com")
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/scan-result.json"));
    }

    @Test(groups = {"regression"}, description = "API-09: text that is not a URL is rejected")
    public void invalidUrlRejected() {
        ScanApi.scanUrl("not a url").then().statusCode(400);
    }
}
