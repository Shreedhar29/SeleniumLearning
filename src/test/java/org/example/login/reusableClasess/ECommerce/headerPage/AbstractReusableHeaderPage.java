package org.example.login.reusableClasess.ECommerce.headerPage;

import org.example.login.reusableClasess.AbstractReusableClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AbstractReusableHeaderPage extends AbstractReusableClass {

    @FindBy(css = ".shopping_cart_link")
    WebElement goToCartButtonWebElement;

    AbstractReusableHeaderPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }

}
