package org.example.login.reusableClasess.ECommerce.CartPage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import javax.lang.model.element.Element;

public class CartReusableMethods extends AbstractReusableCartPage{

    public CartReusableMethods(WebDriver driver){
        super(driver);
    }

    public String getCartQuantity(){
        return cartQuantityWebElement.getText();
    }

    public String getCartProductName(){
        return cartItemNameWebElement.getText();
    }

    public void verifyCartHasProductsToCheckout(){

        int count=0;
        for(WebElement element:cartListWebElement){
            count++;
        }
        System.out.println("Element found: "+count);

    }
    public void checkOut(){
        waitForElementToBeClickable(checkoutButtonWebelement,5);
        javaScriptExecuteClick(checkoutButtonWebelement);


    }

}
