package org.example.Miscelleanous;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.Driver;
import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class BrokenLinks2 {
    public static void main(String[] args)
    {
        String str = "Shreedharr";

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".gf-t")));
        List<WebElement> links= driver.findElements(By.xpath("//li[@class='gf-li']/a"));
      List<String> brokenLinks=   links.stream()
              .map(e -> e.getAttribute("href")).filter(Objects::nonNull)
              .filter(text -> !text.isEmpty())
              .filter(url->{
                  try{
                      HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
                      conn.setRequestMethod("HEAD");
                      Thread.sleep(5);
                      conn.connect();
                      if(conn.getResponseCode()>400){
                          System.out.println(url +" "+conn.getResponseCode() );
                          return true; //"" " "Dpdk
                      }
                  }catch (IOException | InterruptedException e) {
                      throw new RuntimeException(e);

                  }
                  return false;
              }).collect(Collectors.toList());
      brokenLinks.forEach(System.out::println);
    }
}
