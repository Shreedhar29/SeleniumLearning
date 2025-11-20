package org.example.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;

public class Assignment3 {
    private static final Logger log = LoggerFactory.getLogger(Assignment3.class);

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        login(driver,wait);
        checkOut(driver,wait);

    }

    public static void login(WebDriver driver,WebDriverWait wait){
        driver.findElement(By.xpath("//input[@id='username']")).sendKeys("rahulshettyacademy");
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("learning");
        driver.findElement(By.xpath("(//input[@type='radio'])[2]")).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='okayBtn']"))).click();

        WebElement webElement = driver.findElement(By.xpath("//select"));

        Select select = new Select(webElement);
        select.selectByValue("consult");
        driver.findElement(By.id("terms")).click();
        driver.findElement(By.id("signInBtn")).click();

    }
    public static void checkOut(WebDriver driver, WebDriverWait wait){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//app-card")));
        // driver.switchTo().alert().accept();
        List<WebElement> products = driver.findElements(By.xpath("//app-card"));
        for(WebElement product:products){
            wait.until(ExpectedConditions.visibilityOfAllElements( product.findElement(By.xpath("//app-card//button"))));
            product.findElement(By.xpath("//app-card//button")).click();
        }
        driver.findElement(By.xpath("//a[contains(text(),'Checkout')]")).click();

    }
}

