package org.example.RelativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class Example1 {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/angularpractice/");
        WebElement nameWebElement= driver.findElement(By.xpath("//input[@name='name']"));
        System.out.println(driver.findElement(with(By.tagName("label")).above(nameWebElement)).getText());
        WebElement dateWebElement = driver.findElement(By.xpath("//input[@type='date']"));
        driver.findElement(with(By.xpath("//input[@value='Submit']")).below(dateWebElement)).click();
        WebElement labelButtonWebElement= driver.findElement(By.xpath("//label[text()='Student']"));
        driver.findElement(with(By.tagName("input")).toLeftOf(labelButtonWebElement)).click();
        WebElement checkBoxWebElement = driver.findElement(By.id("exampleCheck1"));
        System.out.println(driver.findElement(with(By.tagName("label")).toRightOf(checkBoxWebElement)).getText());
    }
}
