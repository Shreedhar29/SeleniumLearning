package org.example.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class Assignment4 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/");
        driver.findElement(By.linkText("Multiple Windows")).click();
        driver.findElement(By.linkText("Click Here")).click();
        Set<String> windows = driver.getWindowHandles();
        Iterator<String> it = windows.iterator();
        String parentWindow = it.next();
        String childWindow = it.next();

        String childWindowMsg = driver.switchTo().window(childWindow).findElement(By.tagName("h3")).getText();
        String parenWindowMsg = driver.switchTo().window(parentWindow).findElement(By.tagName("h3")).getText();
        System.out.println(childWindowMsg);
        System.out.println(parenWindowMsg);
        driver.quit();

    }
}
