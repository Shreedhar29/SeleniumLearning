package org.example.login.stepDefinitions.ECommerce;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.driverManager.DriverManager;
import org.example.login.reusableClasess.ECommerce.CartPage.CartReusableMethods;
import org.example.login.reusableClasess.ECommerce.Login.LoginValidation;
import org.example.login.reusableClasess.ECommerce.headerPage.HeaderResusableMethods;
import org.example.login.reusableClasess.ECommerce.homePage.HomeReusableMethods;
import org.example.login.reusableClasess.ECommerce.productPage.ProductResusableMethods;
import org.example.login.stepDefinitions.AbstractClass;
import org.openqa.selenium.By;
import org.testng.Assert;

public class ProductAddToCart extends AbstractClass {

    public ProductAddToCart(){
        super(DriverManager.getDriver());
    }

    @Given("User is logged in with valid credentials")
    public void user_is_logged_in_with_valid_credentials() {
        initializeDriver("https://www.saucedemo.com/");
        loginValidation =new LoginValidation(driver);
        loginValidation.userInLoginPage();
        loginValidation.enterUserNameAndPassword("standard_user","secret_sauce");
        loginValidation.clickOnLoginButton();
    }

    @When("User adds {string} to the cart")
    public void user_adds_to_the_cart(String itemName) {
       homeReusableMethods = new HomeReusableMethods(driver);
       homeReusableMethods.selectItem(itemName);
       productResusableMethods = new ProductResusableMethods(driver);

       productResusableMethods.userAddItemToCart();
//         waitForVisibilityOfElement(By.cssSelector(".shopping_cart_link"),5);
//       driver.findElement(By.cssSelector(".shopping_cart_link")).click();
       headerResusableMethods = new HeaderResusableMethods(driver);
       headerResusableMethods.gotToCartPage();


    }

    @Then("The cart should display {int} item")
    public void the_cart_should_display_item(Integer quantity) {
        cartReusableMethods = new CartReusableMethods(driver);
        Assert.assertEquals(cartReusableMethods.getCartQuantity(),Integer.toString(quantity));
    }

    @Then("The cart should contain {string}")
    public void the_cart_should_contain(String productName) {
        Assert.assertEquals(cartReusableMethods.getCartProductName(),productName);
        DriverManager.quiteDriver();
    }

}
