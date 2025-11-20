package org.example.Assignments;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.Random;

public class Assignment6 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        int num = new Random().nextInt(3) + 1;

        WebElement webElement = driver.findElement(By.xpath(("(//div[@id='checkbox-example']//label)["+num+"]")));
        String name = webElement.getText();
        webElement.click();

        Select select = new Select(driver.findElement(By.xpath("//select[@id='dropdown-class-example']")));
        select.selectByVisibleText(name);

        driver.findElement(By.id("name")).sendKeys(name);
        driver.findElement(By.id("alertbtn")).click();
        Alert alert =driver.switchTo().alert();
        String alertMsg = alert.getText();
        alert.accept();

        Assert.assertTrue(alertMsg.contains(name));






    }


}
