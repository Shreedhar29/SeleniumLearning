package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.HashMap;
import java.util.Map;

/**
 * Hello world!
 */
public class App {

    public static void main(String[] args) throws InterruptedException {

        // Example string reverse logic
        String str = "I am shreedhara I work at publicis sapient from 18 aug 2025";
        String[] str_split = str.split(" ");

        for (String word : str_split) {
            System.out.println(stringReverse(word));
        }
    }

    public static String stringReverse(String str) {
        char[] charArr = str.toCharArray();
        char[] rev_str = new char[charArr.length];
        int j = 0;
        for (int i = charArr.length - 1; i >= 0; i--) {
            rev_str[j] = charArr[i];
            j++;
        }
        return new String(rev_str);
    }
}
