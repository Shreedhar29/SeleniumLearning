package org.example.streams;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class WebTableSorting {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
        driver.findElement(By.xpath("//th[@role='columnheader']")).click();
        List<WebElement> webElements =driver.findElements(By.xpath("//tr/td[1]"));
//        List<String>  listOfText= webElements.stream().map(WebElement::getText).collect(Collectors.toList());
//        List<String>  listOfTextSorted = listOfText.stream().sorted().collect(Collectors.toList());
//
//        Assert.assertEquals(listOfTextSorted, listOfText);
//
//
//        webElements.stream().filter(s->s.getText().contains("Beans")).map(WebTableSorting::getPrice).forEach(System.out::println);
        List<String> price;
        do{
          List<WebElement> webElements1 =driver.findElements(By.xpath("//tr/td[1]"));
           price =webElements1.stream().filter(s->s.getText().contains("Dragon fruit")).map(WebTableSorting::getPrice).collect(Collectors.toList());
           if(price.isEmpty()){
               driver.findElement(By.xpath("//a[@aria-label='Next']")).click();
           }

     }while (price.size()>1);
        if(!price.isEmpty()){
            System.out.println("list is not empty");
            price.forEach(System.out::println);
        }



    }


    private static String getPrice(WebElement s) {
        System.out.println("in get price");
        return s.findElement(By.xpath("following-sibling::td[1]")).getText();

    }
}
