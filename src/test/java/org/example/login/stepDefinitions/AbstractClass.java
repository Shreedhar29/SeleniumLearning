package org.example.login.stepDefinitions;

import org.example.login.reusableClasess.ECommerce.CartPage.CartReusableMethods;
import org.example.login.reusableClasess.ECommerce.Login.LoginValidation;
import org.example.login.reusableClasess.ECommerce.checkoutpage.CheckOutReusableMethods;
import org.example.login.reusableClasess.ECommerce.headerPage.HeaderResusableMethods;
import org.example.login.reusableClasess.ECommerce.homePage.HomeReusableMethods;
import org.example.login.reusableClasess.ECommerce.menu.Menu;
import org.example.login.reusableClasess.ECommerce.productPage.ProductResusableMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AbstractClass {

    public WebDriver driver;
    public LoginValidation loginValidation;
    public HomeReusableMethods homeReusableMethods;
    public HeaderResusableMethods headerResusableMethods;
    public CartReusableMethods cartReusableMethods;
    public ProductResusableMethods productResusableMethods;
    public CheckOutReusableMethods checkOutReusableMethods;
    public Menu menu;

    @FindBy(className = "Pke_EE")
    WebElement searchBox;

    By searchBoxLocator = By.className("Pke_EE");

    @FindBy(xpath = "//div[@class='_75nlfW']//div[@class='KzDlHZ']")
    List<WebElement> searchResults;

    By selectedProductLocator = By.cssSelector(".DOjaWF.YJG4Cf");

    @FindBy(css = "li button")
    WebElement addToCartButton;

    By cartElements = By.cssSelector(".JxFEK3._48O0EI");

    @FindBy(css = ".QqFHMw.zA2EfJ._7Pd1Fp")
    WebElement placeOrderButton;

    @FindBy(css = "._38VF5e")
    WebElement loginButton;

    By textAreaLocator = By.cssSelector(".I-qZ4M.vLRlQb");

    @FindBy(xpath = "(//div//input[@type='text'])[2]")
    WebElement textArea;

    @FindBy(css = ".QqFHMw.twnTnD._7Pd1Fp")
    WebElement requestOtpButton;

    @FindBy(css = ".QqFHMw.llMuju.M5XAsp")
    WebElement verifyOtpButton;

    public AbstractClass(WebDriver driver){
        this.driver =driver;

        PageFactory.initElements(driver,this);
    }
    public WebDriverWait getExplicitwait(int seconds){
        return new WebDriverWait(driver,Duration.ofSeconds(seconds));
    }
    public void waitForVisibilityOfElement(By locator,int seconds){
      getExplicitwait(seconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void waitForElementToBeClickable(WebElement clickable,int seconds){
        getExplicitwait(seconds).until(ExpectedConditions.elementToBeClickable(clickable));
    }

    public void initializeDriver(String url){
        driver.get(url);
    }

    public void login(){
        initializeDriver("https://www.saucedemo.com/");
        loginValidation =new LoginValidation(driver);
        loginValidation.userInLoginPage();
        loginValidation.enterUserNameAndPassword("standard_user","secret_sauce");
        loginValidation.clickOnLoginButton();
    }



}
