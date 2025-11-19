package org.example.login.reusableClasess.ECommerce.productPage;

import org.example.login.reusableClasess.AbstractReusableClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AbstractReusableProductPage extends AbstractReusableClass {

    @FindBy(className = "inventory_details_container")
    WebElement selectedItemWebElement;

    @FindBy(id = "add-to-cart")
    WebElement addToCartWebElement;

    By productsListLocator = By.className("inventory_list");

    AbstractReusableProductPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }

}
