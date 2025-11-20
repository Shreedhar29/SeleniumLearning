package org.example.calender;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CalenderPractice {
    public static void main(String[] args) {

        String day="29";
        String month ="11";
        String year ="2024";
        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
        WebDriverWait webDriverWait = new WebDriverWait(driver,Duration.ofSeconds(5));

        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.findElement(By.cssSelector(".react-date-picker__inputGroup")).click();
        driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
        driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
        webDriverWait.until(ExpectedConditions.visibilityOfElementLocated((By.xpath("//button[text()='"+year+"']")))).click();
        driver.findElements(By.cssSelector(".react-calendar__year-view__months__month abbr")).get(Integer.parseInt(month)).click();
        driver.findElement(By.xpath("//abbr[text()='"+day+"']")).click();




    }
}
