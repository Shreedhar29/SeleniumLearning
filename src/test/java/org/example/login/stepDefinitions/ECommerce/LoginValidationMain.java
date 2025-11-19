package org.example.login.stepDefinitions.ECommerce;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.driverManager.DriverManager;
import org.example.login.reusableClasess.ECommerce.Login.LoginValidation;
import org.example.login.stepDefinitions.AbstractClass;
import org.testng.Assert;

public class LoginValidationMain extends AbstractClass {

    public LoginValidationMain(){
        super(DriverManager.getDriver());
    }

    @Given("User is on the login page")
    public void User_is_on_the_login_page(){
        initializeDriver("https://www.saucedemo.com/");
        loginValidation = new LoginValidation(driver);
        loginValidation.userInLoginPage();
    }

     @When("User enters username {string} and password {string}")
     public void user_enters_username_and_password(String userName,String password){
         loginValidation.enterUserNameAndPassword(userName,password);
     }

     @And("clicks on the login button")
     public void clicks_on_the_login_button (){
          loginValidation.clickOnLoginButton();
     }

     @Then("Login should be {string}")
     public void login_should_be(String loginStatusMsg){
         Assert.assertEquals(loginValidation.assertLoginStatus(),loginStatusMsg);
         DriverManager.quiteDriver();
     }
}
