package org.example.login.stepDefinitions;

import org.example.driverManager.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class RunCode extends AbstractClass {

    RunCode(){
        super(DriverManager.getDriver());
    }

    @Test
    public void login() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Login
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Add product and go to cart
        wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-backpack"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".shopping_cart_link"))).click();

        // Checkout
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();

        // Ensure the checkout form is fully loaded
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name")));

        // ✅ Use Actions to simulate real typing (avoids JS issues)
        Actions actions = new Actions(driver);
        actions.click(driver.findElement(By.id("first-name"))).sendKeys("shreedhar").perform();
        actions.click(driver.findElement(By.id("last-name"))).sendKeys("vs").perform();
        actions.click(driver.findElement(By.id("postal-code"))).sendKeys("560067").perform();

        // Wait a short moment to ensure values are processed by the JS framework
        try { Thread.sleep(500); } catch (InterruptedException e) { e.printStackTrace(); }

        // Continue
        wait.until(ExpectedConditions.elementToBeClickable(By.id("continue"))).click();

        // Verify we reached the next page
        wait.until(ExpectedConditions.urlContains("checkout-step-two"));
        System.out.println("Reached checkout step two successfully ✅");
    }

}
