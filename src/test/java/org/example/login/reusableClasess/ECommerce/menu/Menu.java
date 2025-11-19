package org.example.login.reusableClasess.ECommerce.menu;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Menu extends AbstractMenuReusableMethods {

    public Menu(WebDriver driver){
        super(driver);
    }

    public void clickOnMenuButton(){
        waitForElementToBeClickable(menuButtonWebElement,5);
        menuButtonWebElement.click();
    }
    public void selectMenuList(String requiredButton){
        waitForVisibilityOfElement(menuLocator,5);

        if(!menuList.isEmpty()){
        menuList.stream().filter(ele->ele.getText().equalsIgnoreCase(requiredButton)).findFirst().ifPresent(WebElement::click);
        }else {
            System.out.println("menu is empty");
        }

//        waitForElementToBeClickable(logoutButtonWebElement,5);
//        logoutButtonWebElement.click();


    }

}
