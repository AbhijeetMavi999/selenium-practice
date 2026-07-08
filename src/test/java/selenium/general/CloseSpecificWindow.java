package selenium.general;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseSpecificWindow {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(5000);

        driver.findElement(By.linkText("OrangeHRM, Inc")).click();

        // closing by title
//        String tabToCloseTitle = "OrangeHRM";
//        for(String windowIds: driver.getWindowHandles()) {
//            driver.switchTo().window(windowIds);
//            if(driver.getTitle().equals(tabToCloseTitle)) {
//                driver.close();
//                break;
//            }
//        }

        // closing by URL
        String urlToClose = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
        for(String windowIds: driver.getWindowHandles()) {
            driver.switchTo().window(windowIds);
            if(driver.getCurrentUrl().equals(urlToClose)) {
                driver.close();
                break;
            }
        }
    }
}
