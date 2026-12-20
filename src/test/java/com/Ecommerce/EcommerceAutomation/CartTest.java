package com.Ecommerce.EcommerceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void addProductToCart() throws InterruptedException {

        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        Thread.sleep(1000);

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        Thread.sleep(1000);

        driver.findElement(By.id("login-button"))
              .click();

        Thread.sleep(2000);

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack"))
              .click();

        Thread.sleep(2000);

        driver.findElement(By.className("shopping_cart_link"))
              .click();

        Thread.sleep(2000);

        WebElement cartProduct = driver.findElement(
                By.className("inventory_item_name"));

        Assert.assertTrue(cartProduct.isDisplayed());

        System.out.println("Product added to cart successfully!");

        Thread.sleep(2000);
    }
}
