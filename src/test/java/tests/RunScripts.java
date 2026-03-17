package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class RunScripts extends BaseTest {

    @Test(priority = 1)
    public void loginIntoApplication() throws InterruptedException {
        loginAndRegister.setLoginPage(properties.getProperty("email"), properties.getProperty("password") );
        assertTrue(loginAndRegister.dashboardPresent(),"Dashboard logo is missing!!");
    }
    @Test(priority = 2)
    public void VerifyCart() throws InterruptedException {
        toCart.addItems();
    }
    @Test(priority = 3)
    public void logout() throws InterruptedException {
        logoutPage.logoutPage();
        assertTrue(logoutPage.verifyLogoutLog(),"Logo is not displayed!!");
    }
}
