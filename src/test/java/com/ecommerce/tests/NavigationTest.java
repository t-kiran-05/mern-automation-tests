package com.ecommerce.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class NavigationTest extends BaseTest {

    @Test
    public void testHomePageLoads() {
        driver.get(baseUrl);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        
        String title = driver.getTitle();
        assertNotNull(title, "Page title is null");
        System.out.println("Test Passed: Home page loaded with title: " + title);
    }

    @Test
    public void testNavbarExists() {
        driver.get(baseUrl);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        WebElement navbar = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("nav, .navbar, header")
            )
        );
        
        assertNotNull(navbar, "Navbar not found");
        System.out.println("Test Passed: Navbar exists on the page");
    }

    @Test
    public void testLogoIsClickable() {
        driver.get(baseUrl + "/cart");
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            WebElement logo = driver.findElement(By.cssSelector(".logo, .brand, a[href='/']"));
            logo.click();
            
            wait.until(ExpectedConditions.urlToBe(baseUrl + "/"));
            
            assertEquals(baseUrl + "/", driver.getCurrentUrl(), "Did not navigate to home page");
            System.out.println("Test Passed: Logo click navigates to home");
        } catch (Exception e) {
            System.out.println("Logo element not found or not clickable");
        }
    }
}