package org.example.login.stepDefinitions.ECommerce;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.driverManager.DriverManager;
import org.example.login.reusableClasess.ECommerce.Login.LoginValidation;
import org.example.login.reusableClasess.ECommerce.menu.Menu;
import org.example.login.stepDefinitions.AbstractClass;

public class Logout extends AbstractClass {

    public Logout(){
        super(DriverManager.getDriver());
    }

    @Given("User is logged in")
    public void user_is_logged_in() {
       login();
    }

    @When("User clicks on {string} button")
    public void user_clicks_on_logout_button(String requiredButton) {
       menu = new Menu(driver);
       menu.clickOnMenuButton();
       menu.selectMenuList(requiredButton);

    }

    @Then("User should be redirected to login page")
    public void user_should_be_redirected_to_login_page() {
        loginValidation = new LoginValidation(driver);
        loginValidation.assertUserInLoginPage();
    }

}

