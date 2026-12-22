import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {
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
    }
    
    @Test
    public void TestByValidData (){
        driver.findElement(By.id("Email")).sendKeys("wafaa@mail.com");
        driver.findElement(By.id("Password")).sendKeys("Abc@456#");
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("account"))).getText();
        Assert.assertEquals(actualEmail,"wafaa@mail.com");
        //driver.findElement(By.className("ico-logout")).click();
    }

    @Test
    public void TestByAccessAccountAfterLogout() {
        driver.findElement(By.id("Email")).sendKeys("wafaa@mail.com");
        driver.findElement(By.id("Password")).sendKeys("Abc@456#");
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("account"))).getText();
        Assert.assertEquals(actualEmail, "wafaa@mail.com");
        driver.findElement(By.className("ico-logout")).click();
        // Verify logout
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("ico-login")));
        // Try to access a protected page after logout
        driver.get("https://demowebshop.tricentis.com/customer/info");
        wait.until(ExpectedConditions.urlContains("/login"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    public void TestByPasswordIsCaseSensitiveupper (){
        driver.findElement(By.id("Email")).sendKeys("wafaa@mail.com");
        driver.findElement(By.id("Password")).sendKeys("Abc@456#");
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("account"))).getText();
        Assert.assertEquals(actualEmail,"wafaa@mail.com");
    }

    @Test
    public void TestByPasswordIsCaseSensitivelower (){
        driver.findElement(By.id("Email")).sendKeys("wafaa@mail.com");
        driver.findElement(By.id("Password")).sendKeys("abc@456#");
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//span[text()='Login was unsuccessful. Please correct the errors and try again.']"))).getText();
        Assert.assertEquals(actualEmail,"Login was unsuccessful. Please correct the errors and try again.");
    }

    @Test
    public void TestByValidDataRememberMe (){
        driver.findElement(By.id("Email")).sendKeys("wafaa@mail.com");
        driver.findElement(By.id("Password")).sendKeys("Abc@456#");
        driver.findElement(By.id("RememberMe")).click();
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("account"))).getText();
        Assert.assertEquals(actualEmail,"wafaa@mail.com");
    }



    @Test
    public void TestByValidDataUpperLowercaseLettersinEmail() {
        driver.findElement(By.id("Email")).sendKeys("Wafaa@mail.com");
        driver.findElement(By.id("Password")).sendKeys("Abc@456#");
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("account"))).getText();
        Assert.assertEquals(actualEmail, "wafaa@mail.com");
    }
    @Test
    public void TestByWrongEmail() {
        driver.findElement(By.id("Email")).sendKeys("wzw@mm.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//span[text()='Login was unsuccessful. Please correct the errors and try again.']"))).getText();
        Assert.assertEquals(actualEmail,"Login was unsuccessful. Please correct the errors and try again.");

    }

    @Test
    public void TestByInvalidEmail() {
        driver.findElement(By.id("Email")).sendKeys("wzw.com");
        driver.findElement(By.id("Password")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[text()='Please enter a valid email address.']"))).isDisplayed();
        Assert.assertTrue(errorMessage);
    }

    @Test
    public void TestByUnregisteredEmail() {
        driver.findElement(By.id("Email")).sendKeys("wzwz@mm.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//span[text()='Login was unsuccessful. Please correct the errors and try again.']"))).getText();
        Assert.assertEquals(actualEmail,"Login was unsuccessful. Please correct the errors and try again.");

    }

    @Test
    public void TestByWrongPassword (){
        driver.findElement(By.id("Email")).sendKeys("wafaa@mail.com");
        driver.findElement(By.id("Password")).sendKeys("12345678");
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//span[text()='Login was unsuccessful. Please correct the errors and try again.']"))).getText();
        Assert.assertEquals(actualEmail,"Login was unsuccessful. Please correct the errors and try again.");

    }

    @Test
    public void TestByEmptyField (){
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//span[text()='Login was unsuccessful. Please correct the errors and try again.']"))).getText();
        Assert.assertEquals(actualEmail,"Login was unsuccessful. Please correct the errors and try again.");
    }

    @Test
    public void TestByEmptyEmail (){
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//span[text()='Login was unsuccessful. Please correct the errors and try again.']"))).getText();
        Assert.assertEquals(actualEmail,"Login was unsuccessful. Please correct the errors and try again.");
    }

    @Test
    public void TestByEmptyPassword (){
        driver.findElement(By.id("Email")).sendKeys("ww@mm.com");
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated
                (By.xpath("//span[text()='Login was unsuccessful. Please correct the errors and try again.']"))).getText();
        Assert.assertEquals(actualEmail,"Login was unsuccessful. Please correct the errors and try again.");
    }

    @Test
    public void TestByForgetPassword (){
        driver.findElement(By.linkText("Forgot password?")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String expectedUrl = "https://demowebshop.tricentis.com/passwordrecovery";
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        Assert.assertTrue(driver.findElement(By.className("tooltip")).isDisplayed());
    }

    @Test
    public void TestLogout (){
        driver.findElement(By.id("Email")).sendKeys("ww@mm.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("account"))).getText();
        Assert.assertEquals(actualEmail,"ww@mm.com");
        driver.findElement(By.className("ico-logout")).click();
        String expectedUrl = "https://demowebshop.tricentis.com/";
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
