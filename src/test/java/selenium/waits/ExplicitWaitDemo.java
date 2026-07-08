package selenium.waits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitWaitDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(20)); // explicitWait declaration

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        WebElement txtUsername = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@placeholder='Username']")));
        assert txtUsername != null;
        txtUsername.sendKeys("Admin");

        WebElement txtPassword = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@placeholder='password']")));
        assert txtPassword != null;
        txtPassword.sendKeys("admin123");

        WebElement loginBtn = explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@type='submit']")));
        assert loginBtn != null;
        loginBtn.click();

//        driver.close();
    }
}
