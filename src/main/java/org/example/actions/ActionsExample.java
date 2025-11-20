package org.example.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;

public class ActionsExample {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.co.uk/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        if(driver.findElement(By.cssSelector(".a-container")).isDisplayed()) {
//            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
//            driver.findElement(By.xpath("//button[@type='submit']")).click();
//
//        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@data-action-type='DISMISS']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='sp-cc-accept']"))).click();
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(By.id("twotabsearchtextbox")))
                        .click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().build().perform();

        actions.moveToElement(driver.findElement(By.xpath("//div[@id='nav-link-accountList']"))).contextClick().build().perform();



    }
}
