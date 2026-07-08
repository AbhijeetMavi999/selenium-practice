package selenium.alertsandcheckbox;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HandleAlertsUsingExplicitWait {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        // declaration of explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");

        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']"))
                .click();
        Alert myAlert = wait.until(ExpectedConditions.alertIsPresent());

        myAlert.sendKeys("add text in alert for testing purpose...");
        myAlert.accept();
    }
}
