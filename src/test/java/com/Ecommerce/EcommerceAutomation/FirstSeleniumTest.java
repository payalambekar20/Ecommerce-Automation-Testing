package com.Ecommerce.EcommerceAutomation;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstSeleniumTest {

    @Test
    public void openWebsite() {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        String title = driver.getTitle();

        System.out.println("Website Title: " + title);

        Assert.assertEquals(title, "Swag Labs");

        driver.quit();
    }
}