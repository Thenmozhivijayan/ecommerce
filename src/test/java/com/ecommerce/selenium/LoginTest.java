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

public class LoginTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private static final String BASE_URL = "http://localhost:8080";

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test(priority = 1)
    public void testLoginWithValidCredentials() {
        // Navigate to login page
        driver.get(BASE_URL + "/login.html");

        // Enter username
        WebElement usernameField = driver.findElement(By.id("username"));
        usernameField.sendKeys("john_doe");

        // Enter password
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("user123");

        // Click login button
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
        loginButton.click();

        // Wait for redirect to home page
        wait.until(ExpectedConditions.urlContains("index.html"));

        // Verify successful login
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("index.html"), "Login failed - not redirected to home page");
    }

    @Test(priority = 2)
    public void testLoginWithInvalidUsername() {
        // Navigate to login page
        driver.get(BASE_URL + "/login.html");

        // Enter invalid username
        WebElement usernameField = driver.findElement(By.id("username"));
        usernameField.sendKeys("invaliduser");

        // Enter password
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("password123");

        // Click login button
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
        loginButton.click();

        // Wait for error message
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("alert-error")));

        // Verify error message is displayed
        WebElement errorAlert = driver.findElement(By.className("alert-error"));
        Assert.assertTrue(errorAlert.isDisplayed(), "Error message not displayed");
        Assert.assertTrue(errorAlert.getText().contains("Invalid"), "Error message text incorrect");
    }

    @Test(priority = 3)
    public void testLoginWithInvalidPassword() {
        // Navigate to login page
        driver.get(BASE_URL + "/login.html");

        // Enter valid username
        WebElement usernameField = driver.findElement(By.id("username"));
        usernameField.sendKeys("john_doe");

        // Enter invalid password
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("wrongpassword");

        // Click login button
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
        loginButton.click();

        // Wait for error message
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("alert-error")));

        // Verify error message is displayed
        WebElement errorAlert = driver.findElement(By.className("alert-error"));
        Assert.assertTrue(errorAlert.isDisplayed(), "Error message not displayed");
    }

    @Test(priority = 4)
    public void testLoginWithEmptyFields() {
        // Navigate to login page
        driver.get(BASE_URL + "/login.html");

        // Click login button without entering credentials
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
        loginButton.click();

        // Verify form validation (HTML5 required attribute)
        WebElement usernameField = driver.findElement(By.id("username"));
        String validationMessage = usernameField.getAttribute("validationMessage");
        Assert.assertFalse(validationMessage.isEmpty(), "Validation message not shown for empty username");
    }

    @Test(priority = 5)
    public void testAdminLogin() {
        // Navigate to login page
        driver.get(BASE_URL + "/login.html");

        // Enter admin credentials
        WebElement usernameField = driver.findElement(By.id("username"));
        usernameField.sendKeys("admin");

        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("admin123");

        // Click login button
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
        loginButton.click();

        // Wait for redirect to admin page
        wait.until(ExpectedConditions.urlContains("admin.html"));

        // Verify admin login successful
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("admin.html"), "Admin login failed - not redirected to admin page");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
