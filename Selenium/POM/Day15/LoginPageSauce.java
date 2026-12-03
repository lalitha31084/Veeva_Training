package pages;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageSauce {

    WebDriver driver;
    By username = By.id("user-name");
    By password = By.id("password");
    By loginButton = By.id("login-button");
    By menu= By.id("react-burger-menu-btn");
    By logout=By.id("logout_sidebar_link");


    public LoginPageSauce(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String user) throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(loginButton).click();
    }

    public void menu(){
        driver.findElement(menu).click();
    }

    public void logout() throws InterruptedException {
        Thread.sleep(3000);
        driver.findElement(logout).click();
    }
    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }
    public String getError(){
        return driver.findElement(By.className("error-message-container error")).getText();
    }
}

