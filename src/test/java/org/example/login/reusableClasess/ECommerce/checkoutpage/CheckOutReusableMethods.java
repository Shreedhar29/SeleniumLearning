package org.example.login.reusableClasess.ECommerce.checkoutpage;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Objects;

public class CheckOutReusableMethods extends AbstractReusableCheckoutPage{

    public CheckOutReusableMethods(WebDriver driver){
        super(driver);
    }

    public void enterDetails(String firstName, String lastName, String postalCode) {
        WebDriverWait wait =getExplicitWait(5);

        WebElement firstNameEl = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name")));
        WebElement lastNameEl = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("last-name")));
        WebElement postalCodeEl = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("postal-code")));

        firstNameEl.click();
        firstNameEl.sendKeys(firstName);

        lastNameEl.click();
        lastNameEl.sendKeys(lastName);

        postalCodeEl.click();
        postalCodeEl.sendKeys(postalCode);

        System.out.println("Entered: " + firstName + " " + lastName + " " + postalCode);
    }

    public void confirmOrder() throws InterruptedException {
      waitForElementToBeClickable(continueButtonWebElement,5);
        Thread.sleep(500);
      continueButtonWebElement.click();
    }

    public void placeOrder(){
       // Assert.assertFalse(cartListWebElement.isEmpty(),"cart is Empty");
        waitForElementToBeClickable(finishButtonWebElement,5);
        finishButtonWebElement.click();
    }

    public void verifyConfirmationMessage(String msg){
        waitForVisibilityOfElement(finalPageLocator,5);
        Assert.assertEquals(finalSuccessMessageWebElement.getText(),msg);
    }
}