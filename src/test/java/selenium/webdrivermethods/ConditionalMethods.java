package selenium.webdrivermethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditionalMethods {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

//        WebElement title = driver.findElement(By.xpath("//h1[normalize-space()='Automation Testing Practice']"));
//        System.out.println(title.isDisplayed());
//        System.out.println(title.isEnabled());
//        System.out.println(title.isSelected());

        WebElement radioBtn = driver.findElement(By.id("male"));
        radioBtn.click();
        System.out.println(radioBtn.isDisplayed());
        System.out.println(radioBtn.isEnabled());
        System.out.println(radioBtn.isSelected());

        driver.quit();
    }
}

// isDisplayed() - Visibility = Checks whether the element is visible to the user.
// isEnabled() - Interactivity = Checks whether the element is enabled and can be interacted with.
// isSelected() - Selection state = Used for checkbox, radio buttons, <option> elements in dropdowns.

