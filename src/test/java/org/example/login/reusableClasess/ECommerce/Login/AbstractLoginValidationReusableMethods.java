package org.example.login.reusableClasess.ECommerce.Login;

import org.example.login.reusableClasess.AbstractReusableClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AbstractLoginValidationReusableMethods extends AbstractReusableClass {

    By loginPageLocator = By.className("login_container");

    @FindBy(id = "user-name")
    WebElement userNameWebElement;

    @FindBy(id="password")
    WebElement passwordWebElement;

    @FindBy(id="login-button")
    WebElement loginButtonWebElement;

    @FindBy(css ="div h3")
    WebElement errorMsgWebElement;

    By homePageLocator = By.id("contents_wrapper");

     public AbstractLoginValidationReusableMethods(WebDriver driver){
         super(driver);
         PageFactory.initElements(driver,this);
     }



}
