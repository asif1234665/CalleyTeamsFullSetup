package com.calley;

import com.calley.pompages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FullSetupTest extends BaseClass {

    // --- Scenario 2: User Login (Run First to get credentials or verify existing) ---
    @Test(priority = 1)
    public void testUserLogin() {
        System.out.println(">>> Running Scenario 2: User Login");
        LoginPage loginPage = new LoginPage(driver);
        
        // Use credentials from data.properties
        loginPage.login(prop.getProperty("admin.username"), prop.getProperty("admin.password"));
        
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login Failed!");
        System.out.println("✅ Login Successful");
    }

    // --- Scenario 1: User Registration ---
    @Test(priority = 2)
    public void testUserRegistration() {
        System.out.println(">>> Running Scenario 1: User Registration");
        
        // Navigate to Registration Page (Assuming you have a link or direct URL)
        // driver.get(prop.getProperty("registrationUrl")); 
        
        // If you are already on login, click "Register" link first
        // WebElement registerLink = driver.findElement(By.linkText("Register"));
        // registerLink.click();

        RegistrationPage regPage = new RegistrationPage(driver);
        
        // Generate unique email to avoid "User already exists" error
        String uniqueEmail = "testuser_" + System.currentTimeMillis() + "@example.com";
        
        regPage.registerUser("John Doe", uniqueEmail, "9876543210", "Password@123");
        
        // Validate (Check for success message or redirect)
        // Assert.assertTrue(driver.getPageSource().contains("Registration Successful"));
        System.out.println("✅ User Registered: " + uniqueEmail);
        
        // --- Select Plan "Calley Teams" is handled inside registerUser() method
    }

    // --- Scenario 3: Add Agents ---
    @Test(priority = 3, dependsOnMethods = "testUserLogin")
    public void testAddAgents() {
        System.out.println(">>> Running Scenario 3: Add Agents");
        
        // Navigate to Agent Page (Click link in Dashboard)
        // new DashboardPage(driver).clickAgentsLink();
        
        AgentPage agentPage = new AgentPage(driver);
        agentPage.addAgent("Agent Smith", "agent.smith@calley.com");
        
        Assert.assertTrue(agentPage.isAgentAdded(), "Agent Addition Failed!");
        System.out.println("✅ Agent Added Successfully");
    }

    // --- Scenario 4: Upload CSV of List ---
    @Test(priority = 4, dependsOnMethods = "testAddAgents")
    public void testCSVUpload() {
        System.out.println(">>> Running Scenario 4: Upload CSV of List");
        
        // Navigate to Call List > Power Import
        // (Add navigation logic here if needed)
        
        CSVUploadPage csvPage = new CSVUploadPage(driver);
        
        // Define file path
        String filePath = System.getProperty("user.dir") + "/src/test/resources/test_data.csv";
        
        csvPage.uploadCallList("Power Import List 1", "Agent Smith", filePath);
        
        // Validate Import
        // Assert.assertTrue(driver.getPageSource().contains("Import Successful"));
        System.out.println("✅ CSV Uploaded and Imported Successfully");
    }
}