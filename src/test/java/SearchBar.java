import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class SearchBar {

    WebDriver driver;
    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-save-password-bubble");
        driver = new ChromeDriver(options);
        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void SearchByEmptyFieald(){
        driver.findElement(By.id("small-searchterms")).sendKeys(Keys.ENTER);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        Assert.assertEquals(alert.getText(), "Please enter some search keyword");
        alert.accept();
    }

    @Test
    public void SearchByFullName(){

        driver.findElement(By.id("small-searchterms")).sendKeys("computing and internet");
        driver.findElement(By.xpath("//input[@value='Search']")).click();
        String expectedUrl = "https://demowebshop.tricentis.com/search?q=computing+and+internet";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Computing and Internet")));
        System.out.println("The current URL is: " + driver.getCurrentUrl());
        Assert.assertEquals(product.getText(),"Computing and Internet");
    }

    @Test
    public void SearchByPartialProductName(){
        driver.findElement(By.id("small-searchterms")).sendKeys("Computing");
        driver.findElement(By.xpath("//input[@value='Search']")).click();
        String expectedUrl = "https://demowebshop.tricentis.com/search?q=Computing";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Computing and Internet")));
        System.out.println("The current URL is: " + driver.getCurrentUrl());
        Assert.assertEquals(product.getText(),"Computing and Internet");
    }

    @Test
    public void SearchByNonExistingProduct(){
        driver.findElement(By.id("small-searchterms")).sendKeys("table");
        driver.findElement(By.xpath("//input[@value='Search']")).click();
        String expectedUrl = "https://demowebshop.tricentis.com/search?q=table";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("result")));
        Assert.assertEquals(message.getText(), "No products were found that matched your criteria.");
    }

    @Test
    public void SearchByNumbers(){
        driver.findElement(By.id("small-searchterms")).sendKeys("2468");
        driver.findElement(By.xpath("//input[@value='Search']")).click();
        String expectedUrl = "https://demowebshop.tricentis.com/search?q=2468";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("result")));
        Assert.assertEquals(message.getText(), "No products were found that matched your criteria.");
    }

    @Test
    public void SearchBySpacesOnly(){
        driver.findElement(By.id("small-searchterms")).sendKeys(" ");
        driver.findElement(By.xpath("//input[@value='Search']")).click();
        String expectedUrl = "https://demowebshop.tricentis.com/search?q=+";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("warning")));
        Assert.assertEquals(message.getText(), "Search term minimum length is 3 characters");
    }

    @Test
    public void SearchByDifferentLetterCase(){
        driver.findElement(By.id("small-searchterms")).sendKeys("Computing And Internet");
        driver.findElement(By.xpath("//input[@value='Search']")).click();
        String expectedUrl = "https://demowebshop.tricentis.com/search?q=Computing+And+Internet";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Computing and Internet")));
        System.out.println("The current URL is: " + driver.getCurrentUrl());
        Assert.assertEquals(product.getText(),"Computing and Internet");
    }

    @Test
    public void SearchUsingEnterkey(){
            driver.findElement(By.id("small-searchterms")).sendKeys("book");
            driver.findElement(By.id("small-searchterms")).sendKeys(Keys.ENTER);
            String expectedUrl = "https://demowebshop.tricentis.com/search?q=book";
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.urlToBe(expectedUrl));
            String actualUrl = driver.getCurrentUrl();
            Assert.assertEquals(actualUrl,expectedUrl);
            WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Health Book")));
            System.out.println("The current URL is: " + driver.getCurrentUrl());
            Assert.assertEquals(product.getText(),"Health Book");
    }

    @Test
    public void SearchBySpecialCharacters(){
        driver.findElement(By.id("small-searchterms")).sendKeys("computer #");
        driver.findElement(By.xpath("//input[@value='Search']")).click();
        String expectedUrl = "https://demowebshop.tricentis.com/search?q=computer+%23";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("result")));
        Assert.assertEquals(message.getText(), "No products were found that matched your criteria.");
        WebElement searchBar = driver.findElement(By.id("Q"));
        Assert.assertEquals(searchBar.getAttribute("value"), "computer #");
    }

    @Test
    public void SearchByleadingSpaces(){
        driver.findElement(By.id("small-searchterms")).sendKeys(" book");
        driver.findElement(By.id("small-searchterms")).sendKeys(Keys.ENTER);
        String expectedUrl = "https://demowebshop.tricentis.com/search?q=+book";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Health Book")));
        System.out.println("The current URL is: " + driver.getCurrentUrl());
        Assert.assertEquals(product.getText(),"Health Book");
    }

    @Test
    public void SearchByTraillingSpace(){
        driver.findElement(By.id("small-searchterms")).sendKeys("book ");
        driver.findElement(By.id("small-searchterms")).sendKeys(Keys.ENTER);
        String expectedUrl = "https://demowebshop.tricentis.com/search?q=book+";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Health Book")));
        System.out.println("The current URL is: " + driver.getCurrentUrl());
        Assert.assertEquals(product.getText(),"Health Book");
    }

    @Test
    public void SearchByLeadingTraillingSpace (){
        driver.findElement(By.id("small-searchterms")).sendKeys(" book ");
        driver.findElement(By.id("small-searchterms")).sendKeys(Keys.ENTER);
        String expectedUrl = "https://demowebshop.tricentis.com/search?q=+book+";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Health Book")));
        System.out.println("The current URL is: " + driver.getCurrentUrl());
        Assert.assertEquals(product.getText(),"Health Book");
    }

    @Test
    public void SearchByTwoCharacters(){
        driver.findElement(By.id("small-searchterms")).sendKeys("bo");
        driver.findElement(By.id("small-searchterms")).sendKeys(Keys.ENTER);
        String expectedUrl = "https://demowebshop.tricentis.com/search?q=bo";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("warning")));
        Assert.assertEquals(message.getText(), "Search term minimum length is 3 characters");
    }

    @Test
    public void SearchByThreeCharacters(){
        driver.findElement(By.id("small-searchterms")).sendKeys("boo");
        driver.findElement(By.id("small-searchterms")).sendKeys(Keys.ENTER);
        String expectedUrl = "https://demowebshop.tricentis.com/search?q=boo";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Health Book")));
        System.out.println("The current URL is: " + driver.getCurrentUrl());
        Assert.assertEquals(product.getText(),"Health Book");
    }

    @Test
    public void SearchReturnsAllMatchingProducts (){
        driver.findElement(By.id("small-searchterms")).sendKeys("computer");
        driver.findElement(By.id("small-searchterms")).sendKeys(Keys.ENTER);
        String expectedUrl = "https://demowebshop.tricentis.com/search?q=computer";
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl,expectedUrl);
        Assert.assertTrue(driver.findElement(By.linkText("Build your own cheap computer")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.linkText("Build your own computer")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.linkText("Build your own expensive computer")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.linkText("Simple Computer")).isDisplayed());
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}
