package org.example.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginClass {

    public static void login(WebDriver driver,String name, String pwd) throws InterruptedException {
        Thread.sleep(1000);
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        driver.findElement(By.id("inputUsername")).sendKeys(name);
        driver.findElement(By.name("inputPassword")).sendKeys(pwd);
        driver.findElement(By.className("signInBtn")).click();
    }
}
