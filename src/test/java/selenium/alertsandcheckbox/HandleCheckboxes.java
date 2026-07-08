package selenium.alertsandcheckbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class HandleCheckboxes {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");

        // selecting checkboxes
        // driver.findElement(By.xpath("//input[@id='monday']")).click();
        // driver.findElement(By.xpath("//input[@id='wednesday']")).click();
        // driver.findElement(By.xpath("//input[@id='thursday']")).click();

        // unselect checkbox for wednesday
        // driver.findElement(By.xpath("//input[@id='wednesday']")).click();

        // Select all checkboxes
        List<WebElement> weekCheckboxes = driver.findElements(By
                .xpath("//input[@type='checkbox' and @class='form-check-input']"));
//        for(WebElement checkbox: weekCheckboxes) {
//            checkbox.click();
//        }

        // Unselect checkboxes if they are selected.
        for(int i=0; i<3; i++) {
            weekCheckboxes.get(i).click();
        }
        for(WebElement checkbox: weekCheckboxes) {
            if(checkbox.isSelected()) {
                checkbox.click();
            }
        }


    }
}
