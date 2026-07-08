package selenium.cssselector.basicselectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicSelectors {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
//        driver.get("https://testautomationpractice.blogspot.com/");
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // ID Selector
//        WebElement username = driver.findElement(By.id("name"));
//        username.sendKeys("John");

        // Name Selector
//        WebElement selectGenderMale = driver.findElement(By.name("gender"));
//        selectGenderMale.clear();

        // ClassName Selector
//        WebElement element = driver.findElement(By.className("login-btn"));
//        element.click();
    }
}
