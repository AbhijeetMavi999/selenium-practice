package testng.firsttestcase;

/*
* Open App -> Login -> Logout
* */

import org.testng.annotations.Test;

public class FirstTestCase {

    @Test(priority = 1)
    void openApp() {
        System.out.println("Opening Application...");
    }

    @Test(priority = 2)
    void login() {
        System.out.println("Login Application...");
    }

    @Test(priority = 2)
    void logout() {
        System.out.println("Logout Application...");
    }
}
