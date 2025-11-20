package org.example.testNG;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class Example1 {

    @Test(groups={"Smoke"})
    public void print(){
        System.out.println("Shreedhara");
    }
    @AfterTest
    public void print1(){
        System.out.println("I will execute after test");
    }
    @AfterSuite
    public void print12(){
        System.out.println("I am no 1 but I am executing now");
    }
}
