package selenium.javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingToPageDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll down the page using pixel number
//        js.executeScript("window.scrollBy(0, 3000)", ""); // 3000 is the pixel number
//        System.out.println(js.executeScript("return window.pageYOffset;")); // It return the pixel of page

        // Scroll the page till element is visible
//        WebElement element = driver.findElement(By.xpath("//table[@class='two-column td-image']//tr//td[normalize-space()='Finland']"));
//        js.executeScript("arguments[0].scrollIntoView();", element);

        // Scroll till end of the page
//        js.executeScript("window.scrollBy(0, document.body.scrollHeight)");

//        Thread.sleep(3000);

        // Scroll to start of the page
//        js.executeScript("window.scrollBy(0, -document.body.scrollHeight)");
    }
}
