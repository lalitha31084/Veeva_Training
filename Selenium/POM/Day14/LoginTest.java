package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import pages.LoginPage;
public class LoginTest {
        public static void main(String[] args){
            WebDriver driver=new EdgeDriver();
            driver.get("https://maya.adityauniversity.in/");
            driver.manage().window().maximize();
            driver.findElement(By.linkText("Login")).click();
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0,200)");
            LoginPage lp=new LoginPage(driver);

            lp.username("23A91A6108");
            lp.password("Lalitha@121813");
            lp.login();
            lp.logout();

        }
}


