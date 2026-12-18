package com.Ecommerce.EcommerceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CartTest extends BaseTest {

    @Test
    public void addProductToCart() throws InterruptedException {

        // Login
        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        Thread.sleep(1000);

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        Thread.sleep(1000);

        driver.findElement(By.id("login-button"))
              .click();

        Thread.sleep(2000);

        // Add product
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack"))
              .click();

        Thread.sleep(2000);

        // Open cart
        driver.findElement(By.className("shopping_cart_link"))
              .click();

        Thread.sleep(1000);

        // Verify cart item
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        WebElement cartItem = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("cart_item")));

        Assert.assertTrue(cartItem.isDisplayed());

        System.out.println("Product added to cart successfully!");

        Thread.sleep(2000);
    }
}