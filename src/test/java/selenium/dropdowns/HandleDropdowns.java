package selenium.dropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class HandleDropdowns {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        WebElement countries = driver.findElement(By.xpath("//select[@id='country']"));
        Select countriesList = new Select(countries);

        // Select option from dropdown.
//        countriesList.selectByVisibleText("Germany");
//        countriesList.selectByValue("canada");
        countriesList.selectByIndex(5);

        // Capture the all options from dropdown
        List<WebElement> options = countriesList.getOptions();
        for(WebElement option: options) {
            System.out.print(option.getText()+" | ");
        }

        driver.close();
    }
}
