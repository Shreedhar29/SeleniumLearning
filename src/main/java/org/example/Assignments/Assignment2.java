package org.example.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Assignment2 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/angularpractice/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Shreedhara");
        driver.findElement(By.cssSelector("input[name='email']")).sendKeys("shreedharvss@gmail.com");
        driver.findElement(By.cssSelector("input[type='checkbox']")).sendKeys("poih2345");
        driver.findElement(By.cssSelector(".form-check-input")).click();
        WebElement webelement = driver.findElement(By.cssSelector("#exampleFormControlSelect1"));
        Select option = new Select(webelement);
        option.selectByVisibleText("Female");
        driver.findElement(By.cssSelector("#inlineRadio2")).click();
        driver.findElement(By.xpath("//input[@type='date']")).sendKeys("19-06-2000");
        driver.findElement(By.xpath("//input[@type='submit']")).click();
       // System.out.println(driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible")).getText());
        Assert.assertEquals(driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible")).getText(),"×\nSuccess! The Form has been submitted successfully!.");



    }
}
