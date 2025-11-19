package org.example.login.reusableClasess.ECommerce.Login;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginValidation extends AbstractLoginValidationReusableMethods {

    public LoginValidation(WebDriver driver){
        super(driver);
    }
      public void userInLoginPage(){
        try {
            waitForVisibilityOfElement(loginPageLocator, 5);
        }
        catch (Exception e){
            System.out.println("****Fail to load Login page****");
            e.printStackTrace();
        }
      }

      public void enterUserNameAndPassword(String userName,String password) {
          try {
              userNameWebElement.sendKeys(userName);
              passwordWebElement.sendKeys(password);
          }catch (Exception e){
              System.out.println("username or password value failed to enter retrying ..... ");
              try{
                  userNameWebElement.sendKeys(userName);
                  passwordWebElement.sendKeys(password);
              }catch (Exception e1){
                  System.out.println("username or password value failed to enter after retyring ");
                  e1.printStackTrace();
              }
          }
      }

      public void clickOnLoginButton(){
        waitForElementToBeClickable(loginButtonWebElement,5);
        loginButtonWebElement.click();
        //clearPopUp();

      }

      public String assertLoginStatus(){
       String status;
        try{
            waitForVisibilityOfElement(homePageLocator,5);
            status = "successful";
        } catch (Exception e) {
            status = "failed";
        }
          return status;
      }

      public void assertUserInLoginPage(){
          waitForVisibilityOfElement(loginPageLocator,5);
      }

}
