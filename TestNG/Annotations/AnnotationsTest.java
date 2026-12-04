package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;

import Pages.AnnotationsPage;
public class AnnotationsTest {
    WebDriver driver;
    AnnotationsPage at;


    @Test
    public void loginTest() throws InterruptedException {
        at.click_btn();
        at.username("23A91A6108");
        at.password("Lalitha@121813");
        at.login();
        System.out.println("Login Test Executed");
        at.logout();
    }
    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
        System.out.println("Browser Closed");
    }
    @BeforeMethod
    public void setup() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://maya.adityauniversity.in/");
        at = new AnnotationsPage(driver);
        System.out.println("Browser Launched");
    }
}
