package org.example.login.reusableClasess.ECommerce.homePage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class HomeReusableMethods extends AbstractReusableHomePage {

    public HomeReusableMethods(WebDriver driver){
        super(driver);
    }

    public void selectItem(String item){
      boolean isProductPresent;
       if(!itemProductList.isEmpty()){
           for(WebElement itemInProduct:itemProductList){
              if(itemInProduct.getText().contains(item)){
                  WebElement click = itemInProduct.findElement(By.cssSelector("div[data-test='inventory-item-name']"));
                  waitForElementToBeClickable(click,5);
                   click.click();
               }
              else{
                  System.out.println("Element not found");
              }
           }
       }else{
           System.out.println("List is empty");
       }
    }

    public void sort(String selectionText){
        Select select = new Select(sortWebElement);
        select.selectByVisibleText(selectionText);
    }

    public void verifyProductSorted(){
        waitForVisibilityOfElement(homePageLocator,5);
        List<Double> priceList = itemProductList.stream()
                .map(WebElement::getText)
                .flatMap(text -> Arrays.stream(text.split("\\n")))          // split each block into lines
                .filter(line -> line.contains("$"))                         // keep only lines that contain a price
                .map(line -> line.replaceAll("[^0-9.]", ""))                // keep only numbers and dots
                .filter(s -> !s.isEmpty())
                .map(Double::parseDouble)                                   // parse as double because of decimals
                .collect(Collectors.toList());

        List<Double> priceListSorted = new ArrayList<>(priceList);

        Collections.sort(priceListSorted);
        Assert.assertEquals(priceList,priceListSorted);
    }

    public void addSomeProductsToCart(){
        waitForElementToBeClickable(tShirtAddToCartButton,5);
        tShirtAddToCartButton.click();
        waitForElementToBeClickable(onesieAddToCartButton,5);
        onesieAddToCartButton.click();
    }

}
