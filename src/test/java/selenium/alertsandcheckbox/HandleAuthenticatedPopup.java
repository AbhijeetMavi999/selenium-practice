package selenium.alertsandcheckbox;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAuthenticatedPopup {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
//        driver.get("https://the-internet.herokuapp.com/basic_auth");

        // syntax to pass username and password in url (username:password)
        driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
    }
}
