package com.Ecommerce.EcommerceAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LogoutTest extends BaseTest {

    @Test
    public void verifyLogout() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        // Enter username
        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        // Enter password
        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        // Click login
        driver.findElement(By.id("login-button"))
              .click();

        // Wait for menu button and click
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("react-burger-menu-btn"))).click();

        // Wait for logout link and click
        By logoutLink = By.id("logout_sidebar_link");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                logoutLink));

        wait.until(ExpectedConditions.elementToBeClickable(
                logoutLink)).click();

        // Verify logout
        WebElement loginButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("login-button")));

        Assert.assertTrue(loginButton.isDisplayed(),
                "Login button should appear after logout");

        System.out.println("Logout successful!");
    }
}
