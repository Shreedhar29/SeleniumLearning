package org.example.login.reusableClasess.ECommerce.homePage;

import org.example.login.reusableClasess.AbstractReusableClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class AbstractReusableHomePage extends AbstractReusableClass {

    public By homePageLocator = By.id("contents_wrapper");

    @FindBy(className = "inventory_list")
    List<WebElement> itemProductList;

    @FindBy(className = "product_sort_container")
    WebElement sortWebElement;

    @FindBy(id = "add-to-cart-sauce-labs-onesie")
    WebElement onesieAddToCartButton;

    @FindBy(id = "add-to-cart-sauce-labs-bolt-t-shirt")
    WebElement tShirtAddToCartButton;


    AbstractReusableHomePage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }
}
