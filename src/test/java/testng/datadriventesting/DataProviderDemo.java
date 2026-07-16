package testng.datadriventesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.time.Duration;

public class DataProviderDemo {

    WebDriver driver;

    // Locators for reuse
    private final By emailField = By.id("input-email");
    private final By passwordField = By.id("input-password");
    private final By loginButton = By.xpath("//input[@value='Login']");
    private final By accountHeader = By.xpath("//h2[normalize-space()='My Account']");
    private final By myAccountMenu = By.xpath("//span[normalize-space()='My Account']");
    private final By logoutLink = By.xpath("//ul//a[normalize-space()='Logout']");

    @BeforeClass
    void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
        driver.manage().window().maximize();
    }

    @Test(dataProvider = "login_data")
    void login(String email, String password) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);

        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);

        driver.findElement(loginButton).click();

        boolean isLoggedIn = driver.findElement(accountHeader).isDisplayed();
        if(isLoggedIn) {
            driver.findElement(myAccountMenu).click();
            driver.findElement(logoutLink).click();
            Assert.assertTrue(true);
        } else {
            Assert.fail();
        }
    }

    @AfterClass
    void tearDown() {
        if(driver != null)
            driver.quit();
    }

    @DataProvider(name = "login_data", indices = {0, 2})
    Object[][] loginData() {
        Object data[][] = {
                {"abc@gmail.com", "abc123"},
                {"johncena4123@gmail.com", "john123"},
                {"roman@gmail.com", "roman8"},
                {"braywhitt@gmail.com", "whi34"}
        };
        return data;
    }
}