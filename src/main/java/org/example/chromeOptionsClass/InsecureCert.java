package org.example.chromeOptionsClass;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class InsecureCert {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.setAcceptInsecureCerts(true);
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://untrusted-root.badssl.com/");
        System.out.println(driver.getTitle());
    }
}
