import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginPageTest {
    WebDriver driver;
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-save-password-bubble");
        driver = new ChromeDriver(options);
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.className("ico-login")).click();
    }

    @Test
    public void TestToolbarRegisterButton(){
        driver.findElement(By.className("ico-register")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String expectedUrl = "https://demowebshop.tricentis.com/register";
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl, "Navigation to Registration page failed");

    }

    @Test
    public void TestNewCustomerRegisterButton(){
        driver.findElement(By.cssSelector("input.button-1.register-button")).click();
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        String expectedUrl = "https://demowebshop.tricentis.com/register";
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl,"Navigation to Registration page failed");
    }
    @Test
    public void TestForgetPasswordButton(){
        driver.findElement(By.linkText("Forgot password?")).click();
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        String expectedUrl = "https://demowebshop.tricentis.com/passwordrecovery";
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
