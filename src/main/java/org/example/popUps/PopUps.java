package org.example.popUps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class PopUps {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        driver.findElement(By.id("name")).sendKeys("Shreedhara");
        driver.findElement(By.id("alertbtn")).click();
        Assert.assertEquals(driver.switchTo().alert().getText(),"Hello Shreedhara, share this practice page and share your knowledge");
        driver.switchTo().alert().accept();
        driver.findElement(By.id("name")).sendKeys("Shreedhara");
        driver.findElement(By.id("confirmbtn")).click();



    }
}
