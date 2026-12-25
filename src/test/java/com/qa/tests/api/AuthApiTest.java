package com.qa.tests.api;

import org.testng.annotations.Test;
import com.qa.base.SuiteSetup;
import com.qa.framework.api.AuthApi;
import com.qa.dataproviders.RegistrationDataProvider;
import com.qa.framework.models.RegistrationData;
import com.qa.framework.utils.TestData;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

public class AuthApiTest extends SuiteSetup {

    @Test(groups = {"smoke", "regression"}, description = "API-01: register returns 201 and never exposes the password")
    public void registerReturnsNewUser() {
        String username = TestData.uniqueUsername();
        AuthApi.register(username, TestData.emailFor(username), TestData.PASSWORD)
                .then()
                .statusCode(201)
                .body("username", equalTo(username))
                .body(matchesJsonSchemaInClasspath("schemas/user.json"));
    }

    @Test(groups = {"smoke", "regression"}, description = "API-02: login returns a token that works on /auth/me")
    public void loginTokenWorks() {
        String username = AuthApi.createUser();
        String token = AuthApi.login(username, TestData.PASSWORD)
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/token.json"))
                .extract().path("access_token");
        AuthApi.me(token).then().statusCode(200).body("username", equalTo(username));
    }

    @Test(groups = {"regression"}, description = "API-03: the same username cannot be registered twice")
    public void duplicateUsernameRejected() {
        String username = AuthApi.createUser();
        AuthApi.register(username, "other_" + TestData.emailFor(username), TestData.PASSWORD)
                .then()
                .statusCode(400)
                .body("detail", equalTo("Username already taken"));
    }

    @Test(groups = {"regression"}, dataProvider = "invalidRegistrations", dataProviderClass = RegistrationDataProvider.class,
            description = "API-04: invalid registration data is rejected")
    public void invalidRegistrationRejected(RegistrationData data) {
        String unique = TestData.uniqueUsername();
        AuthApi.register(data.username().replace("{unique}", unique),
                        data.email().replace("{unique}", unique),
                        data.password())
                .then()
                .statusCode(data.status());
    }

    @Test(groups = {"regression", "security"}, description = "SEC-01: a made-up token is rejected")
    public void fakeTokenRejected() {
        AuthApi.me("not.a.realtoken").then().statusCode(401);
    }
}
