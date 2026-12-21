package com.Ecommerce.EcommerceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CartTest extends BaseTest {

    @Test
    public void addProductToCart() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Enter username
        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        // Enter password
        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        // Click login
        driver.findElement(By.id("login-button"))
              .click();

        // Wait and add product
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("add-to-cart-sauce-labs-backpack"))).click();

        // Verify cart badge
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.className("shopping_cart_badge"), "1"));

        // Open cart
        wait.until(ExpectedConditions.elementToBeClickable(
                By.className("shopping_cart_link"))).click();

        // Wait for product to appear
        WebElement cartProduct = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("inventory_item_name")));

        // Verify product name
        Assert.assertEquals(
                cartProduct.getText(),
                "Sauce Labs Backpack"
        );

        System.out.println("Product added to cart successfully!");
    }
}
