package com.calley;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseClass {
    protected WebDriver driver;
    protected Properties prop;

    @BeforeClass
    public void setUp() throws IOException {
        // 1. Load Properties from src/main/resources/data.properties
        prop = new Properties();
        // Note: Since tests run from project root, this path is correct
        FileInputStream ip = new FileInputStream("src/main/resources/data.properties");
        prop.load(ip);

        // 2. Setup Browser based on properties
        String browserName = prop.getProperty("browser");
        
        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else {
            System.out.println("Invalid browser name in properties file. Defaulting to Chrome.");
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }

        // 3. Configure Browser
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies(); // Clean slate for every test

        // 4. Navigate to the Base URL (Login Page)
        // Ensure data.properties has 'baseUrl' pointing to the login page
        String url = prop.getProperty("baseUrl");
        if (url != null && !url.isEmpty()) {
            driver.get(url);
        } else {
            throw new RuntimeException("baseUrl is missing in data.properties");
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // Close browser and end session
        }
    }
}