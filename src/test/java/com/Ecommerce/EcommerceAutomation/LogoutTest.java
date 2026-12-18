package com.Ecommerce.EcommerceAutomation;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    @Test
    public void verifyLogout() throws InterruptedException {

        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        Thread.sleep(1000);

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        Thread.sleep(1000);

        driver.findElement(By.id("login-button"))
              .click();

        Thread.sleep(2000);

        driver.findElement(By.id("react-burger-menu-btn"))
              .click();

        Thread.sleep(1000);

        driver.findElement(By.id("logout_sidebar_link"))
              .click();

        Thread.sleep(2000);

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains("saucedemo.com"));

        System.out.println("Logout successful!");
    }
}