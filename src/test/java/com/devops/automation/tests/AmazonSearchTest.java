package com.devops.automation.tests;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class AmazonSearchTest {

    WebDriver driver;

    @Parameters("browser")
    @Test
    public void searchProductOnAmazon(String browser) throws Exception {

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new RemoteWebDriver(new URL("http://localhost:4444"), new ChromeOptions());
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new RemoteWebDriver(new URL("http://localhost:4444"), new FirefoxOptions());
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new RemoteWebDriver(new URL("http://localhost:4444"), new EdgeOptions());
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://www.amazon.in");

        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iPhone 16");
        driver.findElement(By.id("nav-search-submit-button")).click();

        String pageTitle = driver.getTitle();
        System.out.println("Browser: " + browser);
        System.out.println("Page Title: " + pageTitle);

        Assert.assertTrue(pageTitle.toLowerCase().contains("iphone"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}