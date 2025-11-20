package org.example.Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Assignment7 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(-50,500)");
       // js.executeScript("document.querySelector('')")
        int sum=0;
       List<WebElement> column_data3= driver.findElements(By.cssSelector(".table-display td:nth-child(3)"));
       for(WebElement data:column_data3){
           sum+=Integer.parseInt(data.getText());
       }
        System.out.println(sum);

        System.out.println(driver.findElements(By.cssSelector(".table-display tr")).size());
        System.out.println(driver.findElements(By.cssSelector(".table-display tr:nth-child(1) th")).size());
        List<WebElement> column_data = driver.findElements(By.cssSelector(".table-display tr:nth-child(2) td"));
        for(WebElement data:column_data){
            System.out.println(data.getText());
        }


    }
}
