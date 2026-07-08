package selenium.tables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandleStaticTable {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        // Find total number of rows in table
        System.out.println("Number of rows: "+driver.findElements(By
                .xpath("//table[@name='BookTable']//tr")).size());

        // Find total number of columns in table
        System.out.println("Number of columns: "+driver.findElements(By
                .xpath("//table[@name='BookTable']//th")).size());

        // Read data from specific row and column (eg: wanted to capture data from 5th row and 1st column)
//        String data = driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
//        System.out.println("Data from 5th row and 1st column: "+data);

        // Read data from all the rows and columns
//        for(int row=2; row<=7; row++) {
//            for(int col=1; col<=4; col++) {
//                System.out.println(driver.findElement(By
//                        .xpath("//table[@name='BookTable']//tr["+row+"]//td["+col+"]")).getText());
//            }
//            System.out.println();
//        }

        // Conditional based - Print book name whose author is Mukesh
//        for(int row=2; row<=7; row++) {
//            String authorName = driver.findElement(By
//                    .xpath("//table[@name='BookTable']//tr["+row+"]//td["+2+"]")).getText();
//            if(authorName.equals("Mukesh")) {
//                String bookName = driver.findElement(By
//                        .xpath("//table[@name='BookTable']//tr["+row+"]//td["+1+"]")).getText();
//                System.out.println("Book name: "+bookName);
//            }
//        }

        // conditional based - Find total price of all books
        int totalPrice = 0;
        for(int row=2; row<=7; row++) {
            String price = driver.findElement(By
                    .xpath("//table[@name='BookTable']//tr["+row+"]//td[4]")).getText();
            totalPrice += Integer.parseInt(price);
        }
        System.out.println("Total price of all books: "+totalPrice);
        driver.close();
    }
}
