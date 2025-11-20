package org.example.SwitchingTabsOrWindows;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

public class SwitchingTabs {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/angularpractice/");

        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.switchTo().newWindow(WindowType.TAB);


        Set<String> windows = driver.getWindowHandles();
        Iterator<String> it = windows.iterator();
        String parentWindow = it.next();
        String  childWindow =it.next();

        driver.switchTo().window(childWindow);

        driver.get("https://rahulshettyacademy.com/");
        String courseName= driver.findElement(By.xpath("(//h2/a)[1]")).getText();
        driver.switchTo().window(parentWindow);

        WebElement name = driver.findElement(By.xpath("//input[@name='name']"));
        name.sendKeys(courseName);
        File file =name.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(file,new File("SS1.png"));
        System.out.println(name.getRect().getDimension().width);

    }
}
