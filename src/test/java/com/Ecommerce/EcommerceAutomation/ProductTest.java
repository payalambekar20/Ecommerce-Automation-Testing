package com.Ecommerce.EcommerceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @Test
    public void verifyProductsDisplayed() throws InterruptedException {

        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        Thread.sleep(1000);

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        Thread.sleep(1000);

        driver.findElement(By.id("login-button"))
              .click();

        Thread.sleep(2000);

        WebElement product = driver.findElement(
                By.className("inventory_item"));

        Assert.assertTrue(product.isDisplayed());

        System.out.println("Products are displayed successfully!");

        Thread.sleep(2000);
    }
}