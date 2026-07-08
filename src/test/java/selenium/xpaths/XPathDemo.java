package selenium.xpaths;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");

        // XPath with single attribute
//        driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']"))
//                .sendKeys("Java");

        // XPath with multiple attribute
        driver.findElement(By.xpath("//input[@class='form-control'][@placeholder='Enter Name']"))
                .sendKeys("Peterson");

        // and, or
//        //input[@name='search' and @placeholder='search']
//        //input[@name='search' or @placeholder='search']

        // xpath with contains method
//        //input[contains(@placeholder, 'partial-text')]


        // IMPORTANT: handling dynamic attributes

        // for example one button is changing like Start and Stop. So, we can use attributes like below to find.
//        //*[@id='start' or @id='stop']
//        //*[contains(@id, 'st')]
//        //*[start-with(@id, 'st')]


    }
}
