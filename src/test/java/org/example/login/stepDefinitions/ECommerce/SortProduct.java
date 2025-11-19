package org.example.login.stepDefinitions.ECommerce;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.driverManager.DriverManager;
import org.example.login.reusableClasess.ECommerce.homePage.HomeReusableMethods;
import org.example.login.stepDefinitions.AbstractClass;

public class SortProduct extends AbstractClass {

   public SortProduct(){
        super(DriverManager.getDriver());
    }
    @Given("User is on the products page")
    public void user_is_on_the_products_page() {
        login();
        homeReusableMethods = new HomeReusableMethods(driver);
        waitForVisibilityOfElement(homeReusableMethods.homePageLocator,5);
    }

    @When("User selects sort option {string}")
    public void user_selects_sort_option(String visibleText) {
        System.out.println(visibleText);
       homeReusableMethods.sort(visibleText);
    }

    @Then("Products should be sorted in ascending order by price")
    public void products_should_be_sorted_in_ascending_order_by_price() {
        homeReusableMethods.verifyProductSorted();
    }


}
