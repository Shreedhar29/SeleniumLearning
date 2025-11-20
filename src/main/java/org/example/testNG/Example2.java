package org.example.testNG;

import org.testng.annotations.*;

public class Example2 {

    @Test
    @Parameters(value = "URL")
    public void test1(String url){
        System.out.println("Test 1 "+url);
    }

    @Test(dataProvider = "getData")
    public void testDataProvider(String username,String password){
        System.out.println(username+ " "+password);
    }

    @DataProvider
    public Object[][] getData(){
        Object[][] data = new Object[3][2];
        data[0][0] ="UserName1";
        data[0][1] ="password1";
        data[1][0] ="UserName2";
        data[1][1] ="password2";
        data[2][0] ="UserName3";
        data[2][1] ="password3";
        return data;
    }


}
