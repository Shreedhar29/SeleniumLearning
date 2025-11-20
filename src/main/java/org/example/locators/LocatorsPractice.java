package org.example.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

import java.sql.Driver;
import java.time.Duration;

public class LocatorsPractice {

    public static void main(String[] args) throws InterruptedException {
        String name ="Shreedhara";
        String email="shreedharvss@gmail.com";
        String phoneNumber ="9481319931";
        String password;

        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        LoginClass.login(driver,name,"1234");
        System.out.println(driver.findElement(By.cssSelector("p.error")).getText());

    //  driver.findElement(By.className("forgot-pwd-container")).click();
        driver.findElement(By.linkText("Forgot your password?")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys(name);
        driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys(email);
        driver.findElement(By.cssSelector("form input:nth-child(4)")).sendKeys(phoneNumber);

//

         driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
         password =  driver.findElement(By.cssSelector("form p")).getText();
      // driver.findElement(By.className(".reset-pwd-btn")).click();
        driver.findElement(By.cssSelector(".go-to-login-btn")).click();

        System.out.println(GetPassword.getPassword(password));

          LoginClass.login(driver,name,GetPassword.getPassword(password));
          Thread.sleep(1000);
          Assert.assertEquals(driver.findElement(By.tagName("p")).getText(),"You are successfully logged in.");
          Assert.assertEquals(driver.findElement(By.cssSelector("div.login-container h2")).getText(),"Hello "+name+",");
         // Assert.assertEquals(driver.findElement(By.xpath("//div[@class='login-container']//h2")).getText(),"Hello "+name+",");
        System.out.println(driver.findElement(By.cssSelector("div.login-container h2")).getText());
          driver.findElement(By.xpath("//*[text()='Log Out']")).click();
          driver.quit();

    }
}
