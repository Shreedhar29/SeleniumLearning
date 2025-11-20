package org.example.windows;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class NavigateChildToWindow {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.manage().window().maximize();
        driver.findElement(By.xpath("(//a[@class='blinkingText'])[1]")).click();

        Set<String> windows= driver.getWindowHandles();
          Iterator<String> it = windows.iterator();
          String parentId = it.next();
          String childId = it.next();

        String email= driver.switchTo().window(childId).findElement(By.cssSelector(".im-para.red")).getText().split(" ")[4];
        driver.switchTo().window(parentId).findElement(By.id("username")).sendKeys(email);


    }
}
