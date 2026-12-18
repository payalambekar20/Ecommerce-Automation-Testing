package com.Ecommerce.EcommerceAutomation;



import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() throws InterruptedException {

        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        Thread.sleep(1000);

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        Thread.sleep(1000);

        driver.findElement(By.id("login-button"))
              .click();

        Thread.sleep(2000);

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains("inventory.html"));

        System.out.println("Login successful!");
    }
}