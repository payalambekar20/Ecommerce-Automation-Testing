package com.Ecommerce.EcommerceAutomation;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.saucedemo.com/");

        System.out.println("E-Commerce website opened");
    }

    @AfterMethod
    
    public void tearDown() throws InterruptedException {

        Thread.sleep(2000);

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}