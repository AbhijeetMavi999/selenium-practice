package selenium.webdrivermethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
    navigate().to(URL)
    navigate().back()
    navigate().forward()
    navigate().backward()
*/
public class NavigationalMethodsDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
//        driver.get("https://testautomationpractice.blogspot.com/");

        driver.navigate().to("https://testautomationpractice.blogspot.com/");
        driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.navigate().back();
        System.out.println(driver.getCurrentUrl());

        driver.navigate().forward();
        System.out.println(driver.getCurrentUrl());

        driver.navigate().refresh();
    }
}
