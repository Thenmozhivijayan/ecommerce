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

public class OrderTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private static final String BASE_URL = "http://localhost:8080";

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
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
    public void testPlaceOrder() {
        // Add product to cart
        driver.get(BASE_URL + "/index.html");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("product-card")));
        driver.findElement(By.xpath("//button[contains(text(), 'Add to Cart')]")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("alert-success")));

        // Go to cart
        driver.findElement(By.linkText("Cart")).click();
        wait.until(ExpectedConditions.urlContains("cart.html"));

        // Click Place Order
        WebElement placeOrderButton = driver.findElement(By.xpath("//button[contains(text(), 'Place Order')]"));
        placeOrderButton.click();

        // Accept confirmation
        driver.switchTo().alert().accept();

        // Wait for redirect to orders page
        wait.until(ExpectedConditions.urlContains("orders.html"));

        // Verify on orders page
        Assert.assertTrue(driver.getCurrentUrl().contains("orders.html"), "Not redirected to orders page");
    }

    @Test(priority = 2)
    public void testViewOrderHistory() {
        // Navigate to orders page
        driver.get(BASE_URL + "/orders.html");

        // Wait for page to load
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h1")));

        // Verify page title
        WebElement pageTitle = driver.findElement(By.tagName("h1"));
        Assert.assertEquals(pageTitle.getText(), "My Orders", "Not on orders page");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
