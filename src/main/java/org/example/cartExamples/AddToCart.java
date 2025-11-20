package org.example.cartExamples;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class AddToCart {
    public static void main(String[] args) {

        String[] listedItemsToSearch = {"Cucumber","Potato"};
        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
      //  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
        //button[text()='ADD TO CART']
        List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
        List<String> items= Arrays.asList(listedItemsToSearch);

        for (int i = 0; i < products.size(); i++) {

            String name = products.get(i).getText().split("-")[0].trim();
            if (items.contains(name)) {
                driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
            }
        }
        driver.findElement(By.cssSelector("img[alt='Cart']")).click();
        driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input.promocode")));
        driver.findElement(By.cssSelector("input.promocode")).sendKeys("rahulshettyacademy");

        driver.findElement(By.xpath("//button[@class='promoBtn']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".promoInfo")));
        Assert.assertEquals( driver.findElement(By.cssSelector(".promoInfo")).getText(),"Code applied ..!");

        driver.findElement(By.xpath("//button[text()='Place Order']")).click();
    }

}
