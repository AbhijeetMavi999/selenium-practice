package selenium.webdrivermethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import java.util.Set;

public class GetWindowHandleAndGetWindowHandles {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']"))
                .click();
        Set<String> windowIds = driver.getWindowHandles();
//        System.out.println(windowIds);

        for(String windowId: windowIds) {
            String title = driver.switchTo().window(windowId).getTitle();
            if(title.equals("OrangeHRM")) {
                driver.close();
            }
        }

        driver.quit();
    }
}
