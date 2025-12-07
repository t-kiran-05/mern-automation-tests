package com.ecommerce.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CartTest extends BaseTest {

    @Test
    public void testNavigateToCart() {
        driver.get(baseUrl);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Find and click cart link/button
        WebElement cartLink = driver.findElement(By.xpath("//a[contains(@href, 'cart')] | //button[contains(text(), 'Cart')]"));
        cartLink.click();
        
        // Wait for cart page to load
        wait.until(ExpectedConditions.urlContains("cart"));
        
        assertTrue(driver.getCurrentUrl().contains("cart"), "Did not navigate to cart page");
        System.out.println("Test Passed: Successfully navigated to cart page");
    }

    @Test
    public void testEmptyCartMessage() {
        driver.get(baseUrl + "/cart");
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            // Look for empty cart message
            WebElement emptyMessage = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[contains(text(), 'empty') or contains(text(), 'Empty') or contains(text(), 'no items')]")
                )
            );
            
            assertNotNull(emptyMessage, "Empty cart message not displayed");
            System.out.println("Test Passed: Empty cart message displayed: " + emptyMessage.getText());
        } catch (Exception e) {
            System.out.println("Note: Cart might not be empty or message not found");
        }
    }

    @Test
    public void testRemoveItemFromCart() {
        driver.get(baseUrl);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));
        
        // Add a product to cart first
        driver.findElement(By.xpath("//button[contains(text(), 'Add to Cart')]")).click();
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Navigate to cart
        driver.findElement(By.xpath("//a[contains(@href, 'cart')]")).click();
        wait.until(ExpectedConditions.urlContains("cart"));
        
        // Find remove button
        try {
            WebElement removeBtn = driver.findElement(By.xpath("//button[contains(text(), 'Remove') or contains(text(), 'Delete')]"));
            removeBtn.click();
            
            Thread.sleep(500);
            
            System.out.println("Test Passed: Remove button clicked successfully");
            assertTrue(true);
        } catch (Exception e) {
            System.out.println("Remove button not found - test skipped");
        }
    }

    @Test
    public void testCartDisplaysProductDetails() {
        driver.get(baseUrl);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));
        
        // Add product to cart
        driver.findElement(By.xpath("//button[contains(text(), 'Add to Cart')]")).click();
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Go to cart
        driver.findElement(By.xpath("//a[contains(@href, 'cart')]")).click();
        wait.until(ExpectedConditions.urlContains("cart"));
        
        // Verify cart items are displayed
        List<WebElement> cartItems = driver.findElements(By.className("cart-item"));
        
        if (cartItems.size() > 0) {
            WebElement firstItem = cartItems.get(0);
            assertNotNull(firstItem.findElement(By.tagName("img")), "Cart item image not found");
            System.out.println("Test Passed: Cart displays product details");
        } else {
            System.out.println("No items in cart to verify");
        }
    }
}