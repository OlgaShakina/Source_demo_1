package tests;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {
    @Test
    public void lockedUserTest() {
        loginPage.open();
        loginPage.login("locked_out_user", "secret_sauce");

        boolean isVisible = loginPage.isErrorVisible();
        String errorText = loginPage.getErrorText();

        assertTrue(isVisible, "Error message does not appear");
        assertEquals(errorText, "Epic sadface: Sorry, this user has been locked out.");

    }

    @Test
    public void correctUserTest() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        boolean pageTitleVisible = productsPage.isPageTitleVisible();
        assertTrue(pageTitleVisible);
        assertEquals(productsPage.getPageTitle(), "Products");
    }

    @Test
    public void wrongUserTest() {
        loginPage.open();
        loginPage.login("wrong_user", "wrong_password");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        assertTrue(loginPage.isErrorVisible(), "Error message should be visible");
        assertEquals(loginPage.getErrorText(), "Epic sadface: Username and password do not match any user in this service");
    }

    @Test
    public void emptyPasswordTest() {
        loginPage.open();
        loginPage.login("standard_user", "");

        boolean isVisible = loginPage.isErrorVisible();

        String errorText = loginPage.getErrorText();

        assertTrue(isVisible, "Error message should be visible");
        assertEquals(errorText, "Epic sadface: Password is required");
    }

    @Test
    public void nonExistentUserTest() {
        loginPage.open();
        loginPage.login("non-existent_user", "non-existent_password");

        boolean isVisible = loginPage.isErrorVisible();

        String errorText = loginPage.getErrorText();

        assertTrue(isVisible, "Error message should be visible");
        assertEquals(errorText, "Epic sadface: Username and password do not match any user in this service");
    }
}