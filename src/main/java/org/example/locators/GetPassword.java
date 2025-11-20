package org.example.locators;

public class GetPassword {
    public static String getPassword(String str){
            //Please use temporary password 'rahulshettyacademy' to Login.
        return  str.split("'")[1].split("'")[0];

    }
}
