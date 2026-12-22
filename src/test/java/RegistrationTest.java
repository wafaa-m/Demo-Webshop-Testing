import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class RegistrationTest {
    WebDriver driver;
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
    }
    @Test
    public void registrationTest() {

        driver.findElement(By.className("ico-register")).click();
        driver.findElement(By.id("gender-female")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Wafaa");
        driver.findElement(By.name("LastName")).sendKeys("Mohamed");
        String email = "wafaa" + System.currentTimeMillis() + "@test.com";
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");
        driver.findElement(By.id("register-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("result"))).getText();
        Assert.assertEquals(message, "Your registration completed");

    }
    @Test
    public void registrationTestNoGenderSelected() {
        driver.findElement(By.className("ico-register")).click();

        driver.findElement(By.id("FirstName")).sendKeys("Wafaa");
        driver.findElement(By.name("LastName")).sendKeys("Mohamed");
        String email = "wafaa" + System.currentTimeMillis() + "@test.com";
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");

        driver.findElement(By.id("register-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        String message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("result"))).getText();
        Assert.assertEquals(message, "Your registration completed");
    }

    @Test
    public void registrationTestwithSpecialCharinPW() {
        driver.findElement(By.className("ico-register")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Wafaa");
        driver.findElement(By.name("LastName")).sendKeys("Mohamed");
        String email = "wafaa" + System.currentTimeMillis() + "@test.com";
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("123@456#");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("123@456#");
        driver.findElement(By.id("register-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        String message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("result"))).getText();
        Assert.assertEquals(message, "Your registration completed");
    }

    @Test
    public void registrationTestwithLetterinPW() {
        driver.findElement(By.className("ico-register")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Wafaa");
        driver.findElement(By.name("LastName")).sendKeys("Mohamed");
        String email = "wafaa" + System.currentTimeMillis() + "@test.com";
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("Abc@456#");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("Abc@456#");
        driver.findElement(By.id("register-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        String message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("result"))).getText();
        Assert.assertEquals(message, "Your registration completed");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
