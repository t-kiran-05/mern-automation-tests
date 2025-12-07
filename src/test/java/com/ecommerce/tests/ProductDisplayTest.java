package com.ecommerce.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProductDisplayTest extends BaseTest {

    @Test
    public void testProductsAreDisplayed() {
        driver.get(baseUrl);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Wait for products to load
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));
        
        // Find all product cards
        List<WebElement> products = driver.findElements(By.className("product-card"));
        
        // Verify at least one product is displayed
        assertTrue(products.size() > 0, "No products displayed on the page");
        
        System.out.println("Test Passed: " + products.size() + " products found");
    }

    @Test
    public void testProductHasRequiredFields() {
        driver.get(baseUrl);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));
        
        // Get first product
        WebElement product = driver.findElement(By.className("product-card"));
        
        // Verify product has image
        assertNotNull(product.findElement(By.tagName("img")), "Product image not found");
        
        // Verify product has name/title
        WebElement title = product.findElement(By.cssSelector("h3, h2, .product-name"));
        assertFalse(title.getText().isEmpty(), "Product title is empty");
        
        // Verify product has price
        WebElement price = product.findElement(By.cssSelector(".price, .product-price"));
        assertFalse(price.getText().isEmpty(), "Product price is empty");
        
        System.out.println("Test Passed: Product has all required fields");
    }
}