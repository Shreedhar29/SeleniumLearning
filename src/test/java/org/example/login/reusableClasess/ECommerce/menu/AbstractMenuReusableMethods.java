package org.example.login.reusableClasess.ECommerce.menu;

import org.example.login.reusableClasess.AbstractReusableClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class AbstractMenuReusableMethods extends AbstractReusableClass {

    By loginPageLocator = By.className("login_container");

    @FindBy(className = "bm-burger-button")
    WebElement menuButtonWebElement;

    @FindBy(xpath = "//nav[@class='bm-item-list']//a")
    List<WebElement> menuList;

    By menuLocator = By.className("bm-menu");

    @FindBy(css = "a[data-test='logout-sidebar-link']")
    WebElement logoutButtonWebElement;

     public AbstractMenuReusableMethods(WebDriver driver){
         super(driver);
         PageFactory.initElements(driver,this);
     }



}
