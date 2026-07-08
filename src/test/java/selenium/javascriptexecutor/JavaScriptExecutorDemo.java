package selenium.javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorDemo {
    public static void main(String[] args) {
//        WebDriver driver = new ChromeDriver();
        ChromeDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        JavascriptExecutor js = driver;

        // passing text into inputbox
//        WebElement nameInputBox = driver.findElement(By.id("name"));
//        js.executeScript("arguments[0].setAttribute('value', 'John Cena')", nameInputBox);

        // click on btn
//        WebElement radiobtn = driver.findElement(By.id("male"));
//        js.executeScript("arguments[0].click()", radiobtn);

    }
}
