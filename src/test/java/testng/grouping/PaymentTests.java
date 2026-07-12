package testng.grouping;

import org.testng.annotations.Test;

public class PaymentTests {

    @Test(priority = 1, groups = {"sanity", "regerssion"})
    void paymentInRupees() {
        System.out.println("Payment in Rupees!");
    }

    @Test(priority = 2, groups = {"sanity", "regerssion"})
    void paymentInDollars() {
        System.out.println("Payment in Dollars!");
    }
}
