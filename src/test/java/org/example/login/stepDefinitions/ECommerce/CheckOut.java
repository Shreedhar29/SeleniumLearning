package org.example.login.stepDefinitions.ECommerce;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.driverManager.DriverManager;
import org.example.login.reusableClasess.ECommerce.CartPage.CartReusableMethods;
import org.example.login.reusableClasess.ECommerce.checkoutpage.CheckOutReusableMethods;
import org.example.login.reusableClasess.ECommerce.headerPage.HeaderResusableMethods;
import org.example.login.reusableClasess.ECommerce.homePage.HomeReusableMethods;
import org.example.login.reusableClasess.ECommerce.productPage.ProductResusableMethods;
import org.example.login.stepDefinitions.AbstractClass;

import java.time.Duration;

public class CheckOut extends AbstractClass {

   public CheckOut(){
        super(DriverManager.getDriver());
    }

    @Given("User has items in the cart")
    public void user_has_items_in_the_cart() {
         login();
         homeReusableMethods = new HomeReusableMethods(driver);

         homeReusableMethods.addSomeProductsToCart();

         headerResusableMethods = new HeaderResusableMethods(driver);
         headerResusableMethods.gotToCartPage();

         cartReusableMethods = new CartReusableMethods(driver);
         cartReusableMethods.verifyCartHasProductsToCheckout();
    }

    @When("User proceeds to checkout")
    public void user_proceeds_to_checkout() {
          cartReusableMethods.checkOut();

    }

    @When("enters first name {string}, last name {string}, and postal code {string}")
    public void enters_first_name_last_name_and_postal_code(String firstName, String lastName, String postalCode) {
              checkOutReusableMethods = new CheckOutReusableMethods(driver);
              checkOutReusableMethods.enterDetails(firstName,lastName,postalCode);

    }

    @When("confirms the order")
    public void confirms_the_order() throws InterruptedException {
        checkOutReusableMethods.confirmOrder();
    }

    @Then("Order should be placed successfully")
    public void order_should_be_placed_successfully() {
          checkOutReusableMethods.placeOrder();
    }

    @Then("User should see a confirmation message {string}")
    public void user_should_see_a_confirmation_message(String msg) {
          checkOutReusableMethods.verifyConfirmationMessage(msg);
    }

}
