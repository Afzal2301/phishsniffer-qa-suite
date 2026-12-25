package com.qa.tests.api;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.qa.base.SuiteSetup;
import com.qa.framework.api.AuthApi;
import com.qa.framework.api.HistoryApi;
import com.qa.framework.api.ScanApi;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.equalTo;
import static io.restassured.RestAssured.given;
import com.qa.framework.api.Specs;

public class HistoryApiTest extends SuiteSetup {

    private String ownerToken;
    private String otherToken;
    private int scanId;

    @BeforeClass(alwaysRun = true)
    public void createUsersAndScan() {
        ownerToken = AuthApi.createUserAndGetToken();
        otherToken = AuthApi.createUserAndGetToken();
        scanId = ScanApi.uploadEml("sample-phish.eml", ownerToken)
                .then().statusCode(200).extract().path("scan_id");
    }

    @Test(groups = {"smoke", "regression"}, description = "TC-08: a signed-in user's scan is saved in history")
    public void scanAppearsInHistory() {
        HistoryApi.list(ownerToken).then().statusCode(200).body("id", hasItem(scanId));
    }

    @Test(groups = {"regression"}, description = "TC-12: a report can be exported as JSON, HTML and PDF")
    public void reportExportsInAllFormats() {
        HistoryApi.export(scanId, "json", ownerToken).then().statusCode(200)
                .contentType(containsString("application/json")).body("scan_id", equalTo(scanId));
        HistoryApi.export(scanId, "html", ownerToken).then().statusCode(200)
                .contentType(containsString("text/html"));
        HistoryApi.export(scanId, "pdf", ownerToken).then().statusCode(200)
                .contentType(containsString("application/pdf"));
    }

    @Test(groups = {"regression", "security"}, description = "SEC-02: history needs a login")
    public void historyNeedsLogin() {
        given().spec(Specs.plain()).get("/history/").then().statusCode(401);
    }

    @Test(groups = {"regression", "security"}, description = "SEC-03: one user cannot read, export or delete another user's scan")
    public void otherUserCannotTouchScan() {
        HistoryApi.get(scanId, otherToken).then().statusCode(404);
        HistoryApi.export(scanId, "json", otherToken).then().statusCode(404);
        HistoryApi.delete(scanId, otherToken).then().statusCode(404);
    }

    @Test(groups = {"regression"}, description = "API-10: the owner can delete a scan",
            dependsOnMethods = {"scanAppearsInHistory", "reportExportsInAllFormats", "otherUserCannotTouchScan"}, alwaysRun = true)
    public void ownerCanDeleteScan() {
        HistoryApi.delete(scanId, ownerToken).then().statusCode(200);
        HistoryApi.get(scanId, ownerToken).then().statusCode(404);
    }
}
