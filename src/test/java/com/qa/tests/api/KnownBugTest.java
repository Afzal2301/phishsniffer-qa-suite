package com.qa.tests.api;

import java.nio.charset.StandardCharsets;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.qa.base.SuiteSetup;
import com.qa.framework.api.AuthApi;
import com.qa.framework.api.ScanApi;
import com.qa.framework.utils.TestData;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;

public class KnownBugTest extends SuiteSetup {

    @Test(groups = {"known-bug"}, description = "BUG-001: latimes.com must not be flagged as typosquatting")
    public void realDomainIsNotTyposquatting() {
        ScanApi.scanUrl("https://www.latimes.com/")
                .then()
                .statusCode(200)
                .body("details.url_analysis.typosquatting.detected", equalTo(false));
    }

    @Test(groups = {"known-bug"}, description = "BUG-004: login must not reveal whether a username exists")
    public void loginErrorsLookTheSame() {
        String wrongPassword = AuthApi.login(AuthApi.createUser(), "WrongPassword1").path("detail");
        String unknownUser = AuthApi.login(TestData.uniqueUsername(), TestData.PASSWORD).path("detail");
        Assert.assertEquals(unknownUser, wrongPassword);
    }

    @Test(groups = {"known-bug"}, description = "BUG-005: a file ending in .EML must be accepted")
    public void upperCaseExtensionAccepted() {
        byte[] content = "From: a@example.com\nSubject: Hi\n\nHello".getBytes(StandardCharsets.UTF_8);
        ScanApi.uploadWithName("MAIL.EML", content).then().statusCode(200);
    }

    @Test(groups = {"known-bug"}, description = "BUG-006: a username made only of spaces must be rejected")
    public void blankUsernameRejected() {
        int spaces = 3 + (int) (Math.random() * 40);
        AuthApi.register(" ".repeat(spaces), TestData.emailFor(TestData.uniqueUsername()), TestData.PASSWORD)
                .then()
                .statusCode(400)
                .body("detail", not(equalTo("Username already taken")));
    }

    @Test(groups = {"known-bug"}, description = "BUG-007: an empty email must not get a verdict")
    public void emptyEmailRejected() {
        ScanApi.scanEmailText("").then().statusCode(400);
    }
}
