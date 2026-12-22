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

public class TestRememberMePersistence {
    WebDriver driver;
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--user-data-dir=C://SeleniumProfiles//LoginTest");
        driver = new ChromeDriver(options);
        //driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void TestByValidDataRememberMePersistence (){
        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("wafaa@mail.com");
        driver.findElement(By.id("Password")).sendKeys("Abc@456#");
        driver.findElement(By.id("RememberMe")).click();
        driver.findElement(By.className("login-button")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("account"))).getText();
        Assert.assertEquals(actualEmail,"wafaa@mail.com");
        driver.quit();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--user-data-dir=C://SeleniumProfiles//LoginTest");
        driver = new ChromeDriver(options);
        driver.get("https://demowebshop.tricentis.com/");
        driver.navigate().refresh();
        WebDriverWait waitt = new WebDriverWait(driver, Duration.ofSeconds(10));
        String realEmail = waitt.until(ExpectedConditions.visibilityOfElementLocated(By.className("account"))).getText();
        Assert.assertEquals(realEmail,"wafaa@mail.com");
        driver.findElement(By.className("ico-logout")).click();
        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
        String reg = wait2.until(ExpectedConditions.visibilityOfElementLocated(By.className("ico-register"))).getText();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
