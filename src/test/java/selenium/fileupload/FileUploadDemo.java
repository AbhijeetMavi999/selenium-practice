package selenium.fileupload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class FileUploadDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // single file upload
//        driver.findElement(By.id("filesToUpload")).sendKeys(
//                "/home/abhijeet-mavi/IdeaProjects/SeleniumPractice/src/test/java/fileupload/notes"
//        );
//        String fileName = driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText();
//        System.out.println(fileName.equals("notes") ? "File uploaded successfully" :
//                "Failed to upload file");

        // Multiple file upload
        String filePath1 = "/home/abhijeet-mavi/IdeaProjects/SeleniumPractice/src/test/java/fileupload/notes";
        String filePath2 = "/home/abhijeet-mavi/IdeaProjects/SeleniumPractice/src/test/java/fileupload/notes2";
        driver.findElement(By.id("filesToUpload")).sendKeys(filePath1+"\n"+filePath2);

        int numberOfFiles = driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
        System.out.println(numberOfFiles == 2 ? "Files uploaded successfully" : "Failed to upload files");
    }
}
