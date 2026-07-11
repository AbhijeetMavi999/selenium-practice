package testng.annotations;

/*
1. Login -> @BeforeMethod
2. Search -> @Test
3. Logout -> @AfterMethod
4. Login ->
5. Advanced search -> @Test
6. Logout
*/

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationsDemo1 {

    @BeforeMethod
    void login() {
        System.out.println("Login...");
    }
    @Test(priority = 1)
    void search() {
        System.out.println("Search...");
    }
    @Test(priority = 2)
    void advSearch() {
        System.out.println("Advanced Search...");
    }
    @AfterMethod
    void logout() {
        System.out.println("Logout...");
    }
}
