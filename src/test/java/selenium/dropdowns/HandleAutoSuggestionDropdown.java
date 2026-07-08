package selenium.dropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandleAutoSuggestionDropdown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.google.com/");
        driver.manage().window().maximize();

        driver.findElement(By.id("APjFqb")).sendKeys("java");
        Thread.sleep(5000);

        List<WebElement> list = driver.findElements(By
                .xpath("//ul[@role='listbox']//li//div[@role='option']"));

        System.out.println(list.size());

        for(WebElement option: list) {
            System.out.println(option.getText());
            if(option.getText().equals("java compiler")) {
                option.click();
                break;
            }
        }
    }
}
