package org.example.login.reusableClasess.ECommerce.checkoutpage;

import org.example.login.reusableClasess.AbstractReusableClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class AbstractReusableCheckoutPage extends AbstractReusableClass {

    @FindBy(id = "first-name")
    WebElement firstNameWebElement;

    @FindBy(id = "last-name")
    WebElement lastNameWebElement;

    By checkoutPageContainerLocator = By.id("checkout_info_container");

    @FindBy(id = "postal-code")
    WebElement postalCodeWebElement;

    @FindBy(id = "continue")
    WebElement continueButtonWebElement;

    @FindBy(id = "checkout")
    WebElement checkoutButtonWebelement;

    @FindBy(className= "cart_list")
    List<WebElement> cartListWebElement;

    @FindBy(id = "finish")
    WebElement finishButtonWebElement;

    By finalPageLocator = By.id("checkout_complete_container");

    @FindBy(tagName = "h2")
    WebElement finalSuccessMessageWebElement;

    AbstractReusableCheckoutPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }
}
