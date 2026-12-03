package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    By user = By.name("roll_no");
    By pass = By.name("password");
    By login = By.xpath("//button[@type='submit']");
    By alert = By.xpath("//button[@class='yes-button']");
    By logout = By.xpath("//button[@class='edu-btn btn-medium']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void username(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(user))
                .sendKeys(username);
    }

    public void password(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(pass))
                .sendKeys(password);
    }

    public void login() {

        wait.until(ExpectedConditions.elementToBeClickable(login)).click();

        wait.until(ExpectedConditions.elementToBeClickable(alert)).click();

        System.out.println("Login Successful");
    }

    public void logout() {

        wait.until(ExpectedConditions.elementToBeClickable(logout)).click();

        System.out.println("Logout Successful");
    }
}
