package com.phishsniffer.qa.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.phishsniffer.qa.base.BaseTest;
import com.phishsniffer.qa.pages.DashboardPage;
import com.phishsniffer.qa.pages.RegisterPage;
import com.phishsniffer.qa.utils.ApiClient;
import com.phishsniffer.qa.utils.TestData;

public class RegisterTest extends BaseTest {

    @Test(description = "TC-01: a new user can register and is taken to the dashboard")
    public void newUserCanRegister() {
        String username = TestData.uniqueUsername();

        DashboardPage dashboard = new RegisterPage(driver)
                .open(BASE_URL)
                .registerAs(username, TestData.emailFor(username), TestData.PASSWORD);

        Assert.assertEquals(dashboard.currentPath(), "/dashboard");
        Assert.assertTrue(dashboard.isSignedIn(), "User should be signed in after registering");
    }

    @Test(description = "TC-02: registering with a username that already exists is rejected")
    public void duplicateUsernameIsRejected() throws Exception {
        String username = TestData.uniqueUsername();
        int status = ApiClient.registerUser(
                BASE_URL, username, TestData.emailFor(username), TestData.PASSWORD);
        Assert.assertEquals(status, 201, "Could not create the first account through the API");

        RegisterPage register = new RegisterPage(driver).open(BASE_URL);
        register.fillForm(username, "other_" + TestData.emailFor(username), TestData.PASSWORD);
        register.clickCreateAccount();

        Assert.assertEquals(register.formError(), "Username already taken");
        Assert.assertEquals(register.currentPath(), "/register");
    }

    @Test(description = "TC-01b: an invalid email address is rejected on the form")
    public void invalidEmailIsRejected() {
        RegisterPage register = new RegisterPage(driver).open(BASE_URL);
        register.fillForm(TestData.uniqueUsername(), "not-an-email", TestData.PASSWORD);
        register.clickCreateAccount();

        Assert.assertEquals(register.emailError(), "Enter a valid email address");
        Assert.assertEquals(register.currentPath(), "/register");
    }

    @Test(description = "TC-01c: a password shorter than 6 characters is rejected")
    public void shortPasswordIsRejected() {
        String username = TestData.uniqueUsername();
        RegisterPage register = new RegisterPage(driver).open(BASE_URL);
        register.fillForm(username, TestData.emailFor(username), "12345");
        register.clickCreateAccount();

        Assert.assertEquals(register.formError(), "Password must be at least 6 characters");
        Assert.assertEquals(register.currentPath(), "/register");
    }
}
