import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class FirstTest extends BaseTest {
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
}
