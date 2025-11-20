package org.example;

<<<<<<< HEAD
=======
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.HashMap;
import java.util.Map;

>>>>>>> 271ae0d (pom updation)
/**
 * Hello world!
 *
 */
public class App 
{
<<<<<<< HEAD
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
    }
=======
    public static void main( String[] args ) throws InterruptedException {
      //  System.setProperty("webdriver.chrome.driver","C:/Users/shrvs1/Downloads/chromedriver-win64/chromedriver-win64.exe");
        //WebDriver driver = new ChromeDriver();
//        WebDriver driver = new FirefoxDriver();
//        driver.get("https://rahulshettyacademy.com");
//        System.out.println(driver.getTitle());
//        driver.quit();
//        String str = "Jennifer Burke (Additional comments) Hello Shreedhara V SJennifer Burke (Additional comments) Hello Shreedhara V S Thanks for reaching out. You can move forward with editing your timesheet now. The below links are a great reference if you need a refresher on editing your";
//        String[] str_split = str.split(" ");
//        Map<String,Integer> map = new HashMap<>();
//        for(String it:str_split){
//          map.put(it,map.getOrDefault(it,0)+1);
//        }
//        System.out.println("Hi");
//        map.forEach((key,value)-> System.out.println(key+" "+value));
//
          String str = "I am shreedhara I work at publicis sapient from 18 aug 2025";
          String[] str_split = str.split(" ");
          for(String word:str_split){
              System.out.println(stringReverse(word));
          }
   }
   public static String stringReverse(String str){
        char[] charArr = str.toCharArray();
        char[] rev_str = new char[charArr.length];
        int j=0;
        for(int i=charArr.length-1;i>=0;i--){
            rev_str[j] = charArr[i];
            j++;
        }
        return new String(rev_str);
   }
>>>>>>> 271ae0d (pom updation)
}
