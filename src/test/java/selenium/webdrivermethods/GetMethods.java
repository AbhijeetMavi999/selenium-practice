package selenium.webdrivermethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.Set;

public class GetMethods {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // get()
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(5000);

        // getTitle()
        System.out.println(driver.getTitle());

        // getCurrentURL()
        System.out.println(driver.getCurrentUrl());

        // getPageSource()
//        System.out.println(driver.getPageSource());

        // getWindowHandle() - widely used method: Return ID of single Browser Window
//        String windowID = driver.getWindowHandle();
//        System.out.println("WINDOW ID: "+windowID);

        // getWindowHandles() - widely used method: Return IDs of multiple browser windows
        driver.findElement(By.linkText("OrangeHRM, Inc")).click();
        Set<String> windowIDs = driver.getWindowHandles();
        System.out.println("Window IDs: "+windowIDs);

        // After all operation - closing the browser
        driver.quit();
    }
}
