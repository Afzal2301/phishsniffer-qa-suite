package com.qa.tests.ui;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.base.BaseTest;
import com.qa.framework.pages.DashboardPage;
import com.qa.framework.pages.RegisterPage;
import com.qa.framework.api.AuthApi;
import com.qa.framework.utils.TestData;

public class RegisterTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, description = "TC-01: a new user can register and is taken to the dashboard")
    public void newUserCanRegister() {
        String username = TestData.uniqueUsername();

        DashboardPage dashboard = new RegisterPage(driver())
                .open(BASE_URL)
                .registerAs(username, TestData.emailFor(username), TestData.PASSWORD);

        Assert.assertEquals(dashboard.currentPath(), "/dashboard");
        Assert.assertTrue(dashboard.isSignedIn(), "User should be signed in after registering");
    }

    @Test(groups = {"regression"}, description = "TC-02: registering with a username that already exists is rejected")
    public void duplicateUsernameIsRejected() {
        String username = TestData.uniqueUsername();
        int status = AuthApi.register(
                username, TestData.emailFor(username), TestData.PASSWORD).statusCode();
        Assert.assertEquals(status, 201, "Could not create the first account through the API");

        RegisterPage register = new RegisterPage(driver()).open(BASE_URL);
        register.fillForm(username, "other_" + TestData.emailFor(username), TestData.PASSWORD);
        register.clickCreateAccount();

        Assert.assertEquals(register.formError(), "Username already taken");
        Assert.assertEquals(register.currentPath(), "/register");
    }

    @Test(groups = {"regression"}, description = "TC-01b: an invalid email address is rejected on the form")
    public void invalidEmailIsRejected() {
        RegisterPage register = new RegisterPage(driver()).open(BASE_URL);
        register.fillForm(TestData.uniqueUsername(), "not-an-email", TestData.PASSWORD);
        register.clickCreateAccount();

        Assert.assertEquals(register.emailError(), "Enter a valid email address");
        Assert.assertEquals(register.currentPath(), "/register");
    }

    @Test(groups = {"regression"}, description = "TC-01c: a password shorter than 6 characters is rejected")
    public void shortPasswordIsRejected() {
        String username = TestData.uniqueUsername();
        RegisterPage register = new RegisterPage(driver()).open(BASE_URL);
        register.fillForm(username, TestData.emailFor(username), "12345");
        register.clickCreateAccount();

        Assert.assertEquals(register.formError(), "Password must be at least 6 characters");
        Assert.assertEquals(register.currentPath(), "/register");
    }
}
