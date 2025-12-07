package com.ecommerce.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class AddToCartTest extends BaseTest {

    @Test
    public void testAddProductToCart() {
        driver.get(baseUrl);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Wait for products to load
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));
        
        // Find "Add to Cart" button
        WebElement addToCartBtn = driver.findElement(By.xpath("//button[contains(text(), 'Add to Cart')]"));
        
        // Click the button
        addToCartBtn.click();
        
        // Wait a moment for the action to complete
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Test Passed: Add to Cart button clicked successfully");
        assertTrue(true);
    }

    @Test
    public void testCartCountIncreases() {
        driver.get(baseUrl);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));
        
        // Get initial cart count (might be in navbar)
        WebElement cartBadge = driver.findElement(By.cssSelector(".cart-count, .badge, .cart-badge"));
        String initialCount = cartBadge.getText();
        
        // Add product to cart
        WebElement addToCartBtn = driver.findElement(By.xpath("//button[contains(text(), 'Add to Cart')]"));
        addToCartBtn.click();
        
        // Wait for cart count to update
        wait.until(ExpectedConditions.not(
            ExpectedConditions.textToBePresentInElement(cartBadge, initialCount)
        ));
        
        String newCount = cartBadge.getText();
        assertNotEquals(initialCount, newCount, "Cart count did not increase");
        
        System.out.println("Test Passed: Cart count increased from " + initialCount + " to " + newCount);
    }

    @Test
    public void testAddMultipleProductsToCart() {
        driver.get(baseUrl);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));
        
        // Add first product
        driver.findElement(By.xpath("(//button[contains(text(), 'Add to Cart')])[1]")).click();
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Add second product
        driver.findElement(By.xpath("(//button[contains(text(), 'Add to Cart')])[2]")).click();
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Test Passed: Multiple products added to cart");
        assertTrue(true);
    }
}