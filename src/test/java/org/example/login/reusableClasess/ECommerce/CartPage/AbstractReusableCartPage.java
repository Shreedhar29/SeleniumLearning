package org.example.login.reusableClasess.ECommerce.CartPage;

import org.example.login.reusableClasess.AbstractReusableClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class AbstractReusableCartPage extends AbstractReusableClass {

    @FindBy(className = "inventory_item_name")
    WebElement cartItemNameWebElement;

    @FindBy(className = "cart_quantity")
    WebElement cartQuantityWebElement;

    By cartListLocator = By.className("cart_list");

    @FindBy(className = "cart_list")
    List<WebElement> cartListWebElement;

    @FindBy(id = "checkout")
    WebElement checkoutButtonWebelement;

    AbstractReusableCartPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }
}
