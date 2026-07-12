package testng.assertions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo1 {

    @Test
    void testTitle() {
        String expectedTitle = "OpenCart";
        String actualTitle = "OpenShop";

        Assert.assertEquals(actualTitle, expectedTitle);
    }
}
