package selenium.datepicker;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class HandleDatePicker {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://jqueryui.com/datepicker/");
        driver.manage().window().maximize();

        // switch to frame
        driver.switchTo().frame(0);

        // Method 1: Using sendKeys()
//        driver.findElement(By.xpath("//input[@id='datepicker']"))
//                .sendKeys("06/17/2026"); // mm/dd/yyyy

        // Method 2: Using datePicker()
        String year = "2025", month = "August", day = "23";
        driver.findElement(By.xpath("//input[@id='datepicker']")).click(); // open a datepicker

        // select month and year
        while(true) {
            String currentMonth = driver
                    .findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String currentYear = driver
                    .findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

            if(currentMonth.equals(month) && currentYear.equals(year)) {
                break;
            }

//            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")); // Next
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click(); // Previous
        }

        // select the date
        List<WebElement> dates = driver.findElements(By
                .xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
        for(WebElement date: dates) {
            if(day.equals(date.getText())) {
                date.click();
                break;
            }
        }

        driver.close();
    }
}
