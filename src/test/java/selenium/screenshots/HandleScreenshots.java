package selenium.screenshots;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

public class HandleScreenshots {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
        driver.manage().window().maximize();

        // 1. Capture Full Page Screenshot
//        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
//        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
        // location where screenshot will be saved.
//        File targetFile = new File(System.getProperty("user.dir")+"/screenshots/FullPageScreenshot.png");
//        sourceFile.renameTo(targetFile); // copy source file to target file

        // 2. Capture screenshot of specific part
        WebElement featuredFlagScreenshot = driver.findElement(By
                .xpath("//img[@alt='Flag of Afghanistan']"));
        File sourceFile = featuredFlagScreenshot.getScreenshotAs(OutputType.FILE);
        File targeFile = new File(System.getProperty("user.dir")+ "/selenium/screenshots/AfghanistanFlag.png");
        sourceFile.renameTo(targeFile);
    }
}
