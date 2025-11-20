package org.example.dropDownMenus;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropDownMenu {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        WebElement webElement  = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
        Select select = new Select(webElement);
        select.selectByIndex(3);
        System.out.println(select.getFirstSelectedOption().getText());
        select.selectByVisibleText("AED");
        System.out.println(select.getFirstSelectedOption().getText());

        select.selectByValue("INR");
        select.getAllSelectedOptions().forEach((s)-> System.out.println(s.getText()));

    }
}
