package com.example;
import org.junit.Assert;
import org.junit.Test;

public class AppTest{
    @Test
    public void testAdd()
    {
        App app=new App();
        int result=app.add(10,20);

        System.out.println("running test"+result);
        Assert.assertEquals(30,result);
        }
}