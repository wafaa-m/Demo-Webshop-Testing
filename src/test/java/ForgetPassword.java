import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class ForgetPassword {
    WebDriver driver;
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-save-password-bubble");
        driver = new ChromeDriver(options);
        //driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.linkText("Forgot password?")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Email")));
    }
    @Test
    public void recoveryByUsedEmail(){

        driver.findElement(By.id("Email")).sendKeys("wafaa@mail.com");
        driver.findElement(By.name("send-email")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String expectedMessage = "Email with instructions has been sent to you.";
        String actualMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("result"))).getText();
        Assert.assertEquals(actualMessage, expectedMessage);
    }

    @Test
    public void recoveryByEmailWithSpace(){

        driver.findElement(By.id("Email")).sendKeys("wafaa @mail.com");
        driver.findElement(By.name("send-email")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String expectedMessage = "Wrong email";
        String actualMessage = wait.until
                (ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@for='Email']"))).getText();
        Assert.assertEquals(actualMessage, expectedMessage);
    }

    @Test
    public void recoveryByUnusedEmail(){

        driver.findElement(By.id("Email")).sendKeys("zwafaa@mail.com");
        driver.findElement(By.name("send-email")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String expectedMessage = "Email not found.";
        String actualMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("result"))).getText();
        Assert.assertEquals(actualMessage, expectedMessage);
    }

    @Test
    public void recoveryByInvalidEmail(){

        driver.findElement(By.id("Email")).sendKeys("zwafaa.com");
        driver.findElement(By.name("send-email")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualMessage = wait.until
                (ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@for='Email']"))).getText();
        Assert.assertEquals(actualMessage, "Wrong email");
    }

    @Test
    public void recoveryByEmptyField(){
        driver.findElement(By.name("send-email")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String expectedMessage = "Enter your email";
        String actualMessage = wait.until
                (ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@for='Email']"))).getText();
        Assert.assertEquals(actualMessage, expectedMessage);

    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

}
