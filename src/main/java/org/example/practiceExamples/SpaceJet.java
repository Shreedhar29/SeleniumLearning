package org.example.practiceExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.sql.Driver;
import java.time.Duration;

public class SpaceJet {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.ixigo.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    //    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//     //   wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".CT_Interstitial")));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='closeButton']")));
        driver.findElement(By.xpath("//button[@id='closeButton']")).click();
       // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input)[1]"))).sendKeys("Bengaluru");


    }
}
