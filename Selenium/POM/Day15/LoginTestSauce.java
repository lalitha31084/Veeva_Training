package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.LoginPageSauce;

import java.util.HashMap;
import java.util.Map;

public class LoginTestSauce {
    public void login(WebDriver driver) throws InterruptedException {
        HashMap<String, String> hm = new HashMap<>();
        hm.put("standard_user", "secret_sauce");
        hm.put("invalid_user", "wrong123");
        hm.put("problem_user", "secret_sauce");
        hm.put("locked_out_user", "secret_sauce");

        for (Map.Entry<String, String> entry : hm.entrySet()) {
            String username = entry.getKey();
            String password = entry.getValue();
            driver.get("https://www.saucedemo.com/");
            LoginPageSauce lp = new LoginPageSauce(driver);
            lp.enterUsername(username);
            lp.enterPassword(password);
            lp.clickLogin();

            Thread.sleep(2000);
            if (driver.getCurrentUrl().contains("inventory.html")) {
                System.out.println(username + " - Login Successful");
                lp.menu();
                lp.logout();
                System.out.println(username + " - Logout Successful");
            } else {
                System.out.println(username + " - Login Failed");
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        LoginTestSauce lts = new LoginTestSauce();
        lts.login(driver);
        driver.quit();
    }
}
