package testng.annotations.beforeandaftertest;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class C2 {

    @Test
    void xyz() {
        System.out.println("XYZ");
    }

    @AfterTest
    void at() {
        System.out.println("Before Test");
    }
}
