package selenium.alertsandcheckbox;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
Alert class has 4 methods:
    1. accept(), 2. dismiss(), 3. getText(), 4. sendKeys()
*/

public class HandleAlerts {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        // normal alert with OK button
//        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']"))
//                .click();
//        driver.switchTo().alert().accept();

        // confirmation alert - Ok & Cancel
//        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']"))
//                .click();
//        Alert myAlert = driver.switchTo().alert();
//        System.out.println(myAlert.getText());
//        myAlert.dismiss();

        // Enter text alert - Ok & Cancel
        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']"))
                .click();
        Thread.sleep(2000);
        Alert myAlert = driver.switchTo().alert();
        myAlert.sendKeys("add text in alert for testing purpose...");
        myAlert.accept();
    }
}
