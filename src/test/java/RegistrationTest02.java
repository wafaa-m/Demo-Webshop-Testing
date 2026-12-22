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

import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class RegistrationTest02 {
    WebDriver driver;
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-save-password-bubble");
        driver = new ChromeDriver(options);
        //driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void registrationAllFieldsEmptyTest() {
        driver.findElement(By.className("ico-register")).click();
        driver.findElement(By.id("register-button")).click();

        Assert.assertTrue(driver.findElement(By.xpath("//span[@for='FirstName']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//span[@for='LastName']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//span[@for='Email']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//span[@for='Password']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.xpath("//span[@for='Password']")).isDisplayed());

    }
    @Test
    public void registrationFirstNameEmptyTest(){
        driver.findElement(By.className("ico-register")).click();

        driver.findElement(By.name("LastName")).sendKeys("Mohamed");
        String email = "wafaa" + System.currentTimeMillis() + "@test.com";
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");

        driver.findElement(By.id("register-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@for='FirstName']"))).isDisplayed());
    }
    @Test
    public void registrationLastNameEmptyTest(){
        driver.findElement(By.className("ico-register")).click();

        driver.findElement(By.id("FirstName")).sendKeys("Wafaa");
        String email = "wafaa" + System.currentTimeMillis() + "@test.com";
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");

        driver.findElement(By.id("register-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@for='LastName']"))).isDisplayed());
    }

    @Test
    public void registrationEmailEmptyTest(){
        driver.findElement(By.className("ico-register")).click();

        driver.findElement(By.id("FirstName")).sendKeys("Wafaa");
        driver.findElement(By.name("LastName")).sendKeys("Mohamed");

        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");

        driver.findElement(By.id("register-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@for='Email']"))).isDisplayed());
    }

    @Test
    public void registrationPassWordEmptyTest(){
        driver.findElement(By.className("ico-register")).click();

        driver.findElement(By.id("FirstName")).sendKeys("Wafaa");
        driver.findElement(By.name("LastName")).sendKeys("Mohamed");
        String email = "wafaa" + System.currentTimeMillis() + "@test.com";
        driver.findElement(By.id("Email")).sendKeys(email);

        driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");

        driver.findElement(By.id("register-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@for='Password']"))).isDisplayed());
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@for='ConfirmPassword']"))).isDisplayed());
    }

    @Test
    public void registrationConfirmPassWordEmptyTest(){
        driver.findElement(By.className("ico-register")).click();

        driver.findElement(By.id("FirstName")).sendKeys("Wafaa");
        driver.findElement(By.name("LastName")).sendKeys("Mohamed");
        String email = "wafaa" + System.currentTimeMillis() + "@test.com";
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("123456");

        driver.findElement(By.id("register-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@for='ConfirmPassword']"))).isDisplayed());
    }



    @Test
    public void registrationMismatchConfirmPassWordTest() {
        driver.findElement(By.className("ico-register")).click();
        driver.findElement(By.id("gender-female")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Wafaa");
        driver.findElement(By.name("LastName")).sendKeys("Mohamed");
        String email = "wafaa" + System.currentTimeMillis() + "@test.com";
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("1234");

        driver.findElement(By.id("register-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@for='ConfirmPassword']"))).isDisplayed());

    }

    @Test
    public void registrationRealTimeinvalidmailformattest() {
        driver.findElement(By.className("ico-register")).click();
        driver.findElement(By.id("gender-female")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Wafaa");
        driver.findElement(By.name("LastName")).sendKeys("Mohamed");
        String email = "wafaa" + System.currentTimeMillis() + "@test";
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("123456");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@for='Email']"))).isDisplayed());


    }

    @Test
    public void registrationShortPasswordtest() {
        driver.findElement(By.className("ico-register")).click();
        driver.findElement(By.id("gender-female")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Wafaa");
        driver.findElement(By.name("LastName")).sendKeys("Mohamed");
        String email = "wafaa" + System.currentTimeMillis() + "@test.com";
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("12345");
        driver.findElement(By.id("ConfirmPassword")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@for='Password']"))).isDisplayed());
    }

    @Test
    public void registrationUsedMailtest(){
        driver.findElement(By.className("ico-register")).click();

        driver.findElement(By.id("FirstName")).sendKeys("Wafaa");
        driver.findElement(By.name("LastName")).sendKeys("Mohamed");
        String email = "wafaa" + System.currentTimeMillis() + "@test.com";
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("7891011");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("7891011");
        driver.findElement(By.id("register-button")).click();

        driver.findElement(By.className("ico-logout")).click();

        driver.findElement(By.className("ico-register")).click();

        driver.findElement(By.id("FirstName")).sendKeys("Wafaa");
        driver.findElement(By.name("LastName")).sendKeys("Mohamed");
        driver.findElement(By.id("Email")).sendKeys(email);
        driver.findElement(By.id("Password")).sendKeys("7891011");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("7891011");

        driver.findElement(By.id("register-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[normalize-space()='The specified email already exists']"))).isDisplayed());
       // Assert.assertTrue(driver.findElement(By.xpath("//li[normalize-space()='The specified email already exists']")).isDisplayed());

    }

    @AfterMethod
    public void tearDown() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }
}
