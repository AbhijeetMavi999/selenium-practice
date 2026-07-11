package testng.annotations.beforeandaftertest;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C1 {

    @Test
    void abc() {
        System.out.println("ABC");
    }

    @BeforeTest
    void bt() {
        System.out.println("Before Test");
    }
}
