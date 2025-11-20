package org.example.testNG;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Example4 {

    @BeforeSuite
    public void test(){
        System.out.println("I am last but I am executing now");
    }

    @AfterTest
    public void test2(){
        System.out.println("I will execute last");
    }

}
