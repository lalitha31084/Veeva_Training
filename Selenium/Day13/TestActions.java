package org.example;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class TestActions {
    public static void main(String [] args) throws InterruptedException{
        WebDriver driver= new EdgeDriver();
        driver.get("https://www.webdriveruniversity.com/Actions/index.html");
        driver.manage().window().maximize();
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,200)");

        // Action
        Actions action=new Actions(driver);
        action
                .moveToElement(driver.findElement(By.className("dropbtn")))
                .moveToElement(driver.findElement(By.className("list-alert")))
                .click()
                .perform();

        Alert alert=driver.switchTo().alert();
        alert.accept();

        action
                .clickAndHold(driver.findElement(By.id("click-box")))
                .perform();

        action
                .dragAndDrop(driver.findElement(By.id("draggable")), driver.findElement(By.id("droppable")))
                .perform();

        action
                .doubleClick(driver.findElement(By.id("double-click")))
                .perform();


       Thread.sleep(3000);
       driver.quit();

    }
}

