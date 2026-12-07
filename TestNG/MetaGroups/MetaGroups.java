package tests;
import org.testng.annotations.Test;

public class MetaGroups {

    // Smoke Group
    @Test(groups = "smoke")
    public void login() {
        System.out.println("Login test");
    }

    @Test(groups = "smoke")
    public void homePage() {
        System.out.println("Home page test");
    }

    @Test(groups = "smoke")
    public void searchProduct() {
        System.out.println("Search product test");
    }

    // Sanity Group
    @Test(groups = "sanity")
    public void verifyProductPrice() {
        System.out.println("Verify product price");
    }

    @Test(groups = "sanity")
    public void verifyCart() {
        System.out.println("Verify cart");
    }

    // Regression Group
    @Test(groups = "regression")
    public void logout() {
        System.out.println("Logout test");
    }

    @Test(groups = "regression")
    public void orderHistory() {
        System.out.println("Order history test");
    }

    // Functional Group
    @Test(groups = "functional")
    public void registration() {
        System.out.println("Registration test");
    }
}
