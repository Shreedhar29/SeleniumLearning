package org.example.login.reusableClasess;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AbstractReusableClass {

    WebDriver driver;

    public AbstractReusableClass(WebDriver driver){
        this.driver =driver;
    }

    public WebDriverWait getExplicitWait(int seconds){
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }
    public void waitForVisibilityOfElement(By locator, int seconds){
        getExplicitWait(seconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void waitForElementToBeClickable(WebElement clickable, int seconds){
        getExplicitWait(seconds).until(ExpectedConditions.elementToBeClickable(clickable));
    }
    public void clearPopUp(){
        driver.switchTo().alert().accept();
    }

    public void javaScriptExecuteClick(WebElement webElement){
        ((JavascriptExecutor)driver).executeScript("arguments[0].click()",webElement);
    }
    public void javaScriptExecuteSendText(WebElement element, String text) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].scrollIntoView(true);" +
                        "arguments[0].value = arguments[1];" +
                        "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                        "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                element, text
        );
    }


    public void waitImplicitly(int seconds){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    public Actions getActions(){
       return new Actions(driver);
    }
}
