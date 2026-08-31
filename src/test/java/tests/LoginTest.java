import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {
    @Test
    public void lockedUserTest() throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "src/test/resources/chrome-mac-arm64");
        //Thread.sleep(2000);
        WebDriverManager.chromedriver().setup();
        System.out.println("Title: " + driver.getTitle());
        driver.findElement(By.cssSelector("[placeholder='Username']")).sendKeys("locked_out_user");
        driver.findElement(By.cssSelector("[placeholder='Password']")).sendKeys("secret_sauce");
        driver.findElement(By.cssSelector("[data-test='login-button']")).click();
        Thread.sleep(2000);
        boolean isVisible = driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed();
        String errorText = driver.findElement(By.cssSelector("[data-test='error']")).getText();

        assertTrue(isVisible);
        assertEquals(errorText, "Epic sadface: Sorry, this user has been locked out.");

    }

    @Test
    public void correctUserTest() {
        System.setProperty("webdriver.chrome.driver", "src/test/resources/chrome-mac-arm64");
        WebDriverManager.chromedriver().setup();
        System.out.println("Title: " + driver.getTitle());
        driver.findElement(By.cssSelector("[placeholder='Username']")).sendKeys("standart_user");
        driver.findElement(By.cssSelector("[placeholder='Password']")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        boolean pageTitleVisible = driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed();
        assertTrue(pageTitleVisible, "Error message does not appear");
    }

    @Test
    public void invalidPasswordTest() {
        WebDriverManager.chromedriver().setup();

        driver.findElement(By.cssSelector("[placeholder='Username']")).sendKeys("locked_out_user");
        driver.findElement(By.cssSelector("[placeholder='Password']")).sendKeys("wrong_password");
        driver.findElement(By.cssSelector("[data-test='login-button']")).click();

        boolean errorVisible = driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed();

        String errorText = driver.findElement(By.cssSelector("[data-test='error']")).getText();

        assertTrue(errorVisible, "Error message should be visible");
        assertEquals(errorText, "Epic sadface: Username and password do not match any user in this service");
    }

    @Test
    public void emptyPasswordTest() {
        WebDriverManager.chromedriver().setup();

        driver.findElement(By.cssSelector("[placeholder='Username']")).sendKeys("standard_user");
        driver.findElement(By.cssSelector("[placeholder='Password']")).sendKeys("");
        driver.findElement(By.cssSelector("[data-test='login-button']")).click();

        boolean errorVisible = driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed();

        String errorText = driver.findElement(By.cssSelector("[data-test='error']")).getText();

        assertTrue(errorVisible, "Error message should be visible");
        assertEquals(errorText, "Epic sadface: Password is required");
    }

    @Test
    public void nonExistentUserTest() {
        WebDriverManager.chromedriver().setup();

        driver.findElement(By.cssSelector("[placeholder='Username']")).sendKeys("non-existent_user");
        driver.findElement(By.cssSelector("[placeholder='Password']")).sendKeys("non-existent_password");
        driver.findElement(By.cssSelector("[data-test='login-button']")).click();

        boolean errorVisible = driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed();

        String errorText = driver.findElement(By.cssSelector("[data-test='Epic sadface: Username is required']")).getText();

        assertTrue(errorVisible, "Error message should be visible");
        assertEquals(errorText, "Epic sadface: Password is required");
    }
}
