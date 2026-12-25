package com.qa.tests.ui;

import com.qa.base.BaseTest;
import com.qa.framework.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FailureDemoTest extends BaseTest {

    @Test(groups = {"failure-demo"}, description = "Fails on purpose to check screenshot, log and report")
    public void failsOnPurpose() {
        LoginPage login = new LoginPage(driver()).open(BASE_URL);
        login.clickSignIn();

        Assert.assertEquals(login.errorMessage(), "This text is wrong on purpose");
    }
}