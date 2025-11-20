package org.example.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Assignment8 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.findElement(By.id("autocomplete")).sendKeys("Ind");
        Actions action = new Actions(driver);
        action.moveToElement(driver.findElement(By.cssSelector(".ui-menu-item-wrapper"))).sendKeys(Keys.ARROW_DOWN,Keys.ENTER).build().perform();
     //   System.out.println(driver.findElement(By.id("autocomplete")).getAttribute("ui-autocomplete-input"));

       }
    }

