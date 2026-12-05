package com.foodorder.tests;

import com.foodorder.base.BaseTest;
import com.foodorder.pages.InventoryPage;
import com.foodorder.pages.LoginPage;
import com.foodorder.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {
    @Test(description = "Verify login with valid credentials")
    public void validLoginTest() {
        LoginPage login = new LoginPage(getDriver()).open();
        login.login(ConfigReader.get("username"), ConfigReader.get("password"));

        Assert.assertTrue(new InventoryPage(getDriver()).isLoaded(),
                "Products page should appear after a successful login");
    }

    @Test(description = "Verify login rejects invalid credentials")
    public void invalidLoginTest() {
        LoginPage login = new LoginPage(getDriver()).open();
        login.login(ConfigReader.get("invalidUsername"), ConfigReader.get("invalidPassword"));

        Assert.assertTrue(login.getErrorMessage().contains("Username and password do not match"),
                "Expected an invalid-credentials error");
    }
}
