package org.example.login.reusableClasess.ECommerce.headerPage;

import org.openqa.selenium.WebDriver;

public class HeaderResusableMethods extends AbstractReusableHeaderPage {

    public HeaderResusableMethods(WebDriver driver){
        super(driver);
    }

    public void gotToCartPage(){
        waitForElementToBeClickable(goToCartButtonWebElement,5);
        javaScriptExecuteClick(goToCartButtonWebElement);
        // goToCartButtonWebElement.click();
    }




}
