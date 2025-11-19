package org.example.driverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverManager {

    private static WebDriver driver;

    private  DriverManager(){}

    public static WebDriver getDriver(){
        if(driver==null){
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-save-password-bubble");
            options.addArguments("--disable-password-manager-reauthentication");
            options.addArguments("--disable-features=PasswordLeakDetection,AutofillServerCommunication");
            options.addArguments("--disable-notifications");

            return new ChromeDriver(options);
        }
        return driver;
    }

    public static void quiteDriver(){
        if(driver!=null){
            driver.quit();
        }
    }
}
