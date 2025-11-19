package org.example.login.reusableClasess.ECommerce.productPage;

import org.example.driverManager.DriverManager;
import org.openqa.selenium.WebDriver;

public class ProductResusableMethods extends AbstractReusableProductPage {

    public ProductResusableMethods(WebDriver driver){
        super(driver);
    }

    public void userAddItemToCart(){

        waitForElementToBeClickable(addToCartWebElement,5);
        addToCartWebElement.click();

        DriverManager.quiteDriver();

       }
    public void waitForProductsToDisplay(){
        waitForVisibilityOfElement(productsListLocator,5);
    }



}
