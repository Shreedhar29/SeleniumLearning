package org.example.limitingwebdriver;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class Scope {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        System.out.println(driver.findElements(By.tagName("a")).size());
        WebElement webElement1 =driver.findElement(By.id("gf-BIG"));
        System.out.println(webElement1.findElements(By.tagName("a")).size());

         WebElement webElement2= webElement1.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
         int len = webElement2.findElements(By.tagName("a")).size();
         for(int i=1;i<len;i++){
            String clickable = Keys.chord(Keys.CONTROL,Keys.ENTER);
            webElement2.findElements(By.tagName("a")).get(i).sendKeys(clickable);
        }
         Set<String> window= driver.getWindowHandles();

        for (String s : window) {
            System.out.println(driver.switchTo().window(s).getTitle());
        }
    }
}
