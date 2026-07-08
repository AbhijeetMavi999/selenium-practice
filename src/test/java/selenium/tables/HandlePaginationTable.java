package selenium.tables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlePaginationTable {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        // Select row which has price $5.99 and $7.99
//        for(int row=1; row<=6; row++) {
//            String price = driver.findElement(
//                    By.xpath("//table[@id='productTable']//tr["+row+"]//td[3]")
//            ).getText();
//
//            System.out.println(price);
//
//            if(price.equals("$5.99") || price.equals("$7.99")) {
//                driver.findElement(By
//                        .xpath("//table[@id='productTable']//tr["+row+"]//td[4]//input"))
//                        .click();
//            }
//        }

        // Print data from 3rd page
        driver.findElement(By.xpath("//ul[@id='pagination']//li[3]"))
                .click();
        for(int row=1; row<=5; row++) {
            for(int col=1; col<=3; col++) {
                System.out.print(driver.findElement(
                        By.xpath("//table[@id='productTable']//tr["+row+"]//td["+col+"]")
                ).getText()+"\t");
            }
            System.out.println();
        }

        driver.close();
    }
}
