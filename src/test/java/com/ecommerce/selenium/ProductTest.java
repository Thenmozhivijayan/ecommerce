package com.ecommerce.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class ProductTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private static final String BASE_URL = "http://localhost:8080";

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Login before each test
        loginAsUser();
    }

    private void loginAsUser() {
        driver.get(BASE_URL + "/login.html");
        driver.findElement(By.id("username")).sendKeys("john_doe");
        driver.findElement(By.id("password")).sendKeys("user123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        wait.until(ExpectedConditions.urlContains("index.html"));
    }

    @Test(priority = 1)
    public void testViewAllProducts() {
        // Navigate to home page
        driver.get(BASE_URL + "/index.html");

        // Wait for products to load
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));

        // Verify products are displayed
        List<WebElement> products = driver.findElements(By.className("product-card"));
        Assert.assertTrue(products.size() > 0, "No products displayed");
    }

    @Test(priority = 2)
    public void testSearchProducts() {
        // Navigate to home page
        driver.get(BASE_URL + "/index.html");

        // Enter search keyword
        WebElement searchInput = driver.findElement(By.id("searchInput"));
        searchInput.sendKeys("Laptop");

        // Click search button
        driver.findElement(By.xpath("//button[text()='Search']")).click();

        // Wait for search results
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));

        // Verify search results contain keyword
        List<WebElement> products = driver.findElements(By.className("product-card"));
        Assert.assertTrue(products.size() > 0, "No search results found");
        
        WebElement firstProduct = products.get(0);
        String productName = firstProduct.findElement(By.tagName("h3")).getText();
        Assert.assertTrue(productName.toLowerCase().contains("laptop"), "Search results don't match keyword");
    }

    @Test(priority = 3)
    public void testFilterByCategory() {
        // Navigate to home page
        driver.get(BASE_URL + "/index.html");

        // Click Electronics category button
        driver.findElement(By.xpath("//button[text()='Electronics']")).click();

        // Wait for filtered products
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));

        // Verify filtered products
        List<WebElement> products = driver.findElements(By.className("product-card"));
        Assert.assertTrue(products.size() > 0, "No products in Electronics category");
    }

    @Test(priority = 4)
    public void testAddToCart() {
        // Navigate to home page
        driver.get(BASE_URL + "/index.html");

        // Wait for products to load
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));

        // Get initial cart count
        WebElement cartCount = driver.findElement(By.id("cartCount"));
        int initialCount = Integer.parseInt(cartCount.getText());

        // Click "Add to Cart" on first product
        WebElement addToCartButton = driver.findElement(By.xpath("//button[contains(text(), 'Add to Cart')]"));
        addToCartButton.click();

        // Wait for success message
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("alert-success")));

        // Verify success message
        WebElement successAlert = driver.findElement(By.className("alert-success"));
        Assert.assertTrue(successAlert.isDisplayed(), "Success message not displayed");
        Assert.assertTrue(successAlert.getText().contains("added to cart"), "Success message text incorrect");

        // Wait for cart count to update
        wait.until(ExpectedConditions.textToBePresentInElement(cartCount, String.valueOf(initialCount + 1)));

        // Verify cart count increased
        int newCount = Integer.parseInt(cartCount.getText());
        Assert.assertEquals(newCount, initialCount + 1, "Cart count not updated");
    }

    @Test(priority = 5)
    public void testViewCart() {
        // Add a product to cart first
        driver.get(BASE_URL + "/index.html");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));
        driver.findElement(By.xpath("//button[contains(text(), 'Add to Cart')]")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("alert-success")));

        // Navigate to cart page
        driver.findElement(By.linkText("Cart")).click();
        wait.until(ExpectedConditions.urlContains("cart.html"));

        // Verify cart page loaded
        Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"), "Not on cart page");

        // Verify cart items are displayed
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("table")));
        WebElement cartTable = driver.findElement(By.tagName("table"));
        Assert.assertTrue(cartTable.isDisplayed(), "Cart table not displayed");
    }

    @Test(priority = 6)
    public void testRemoveFromCart() {
        // Add a product to cart first
        driver.get(BASE_URL + "/index.html");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));
        driver.findElement(By.xpath("//button[contains(text(), 'Add to Cart')]")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("alert-success")));

        // Navigate to cart page
        driver.findElement(By.linkText("Cart")).click();
        wait.until(ExpectedConditions.urlContains("cart.html"));

        // Click remove button
        WebElement removeButton = driver.findElement(By.xpath("//button[contains(text(), 'Remove')]"));
        removeButton.click();

        // Accept confirmation dialog
        driver.switchTo().alert().accept();

        // Wait for success message
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("alert-success")));

        // Verify item removed
        WebElement successAlert = driver.findElement(By.className("alert-success"));
        Assert.assertTrue(successAlert.getText().contains("removed"), "Remove confirmation not shown");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
