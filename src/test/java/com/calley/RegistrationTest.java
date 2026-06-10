
package com.calley;

import com.calley.pompages.RegistrationPage;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseClass {

    @Test(priority = 1)
    public void testNewUserRegistration() {
        System.out.println(">>> Starting Scenario 1: User Registration");

        // 1. Navigate to Registration Page
        // If you have a direct URL, use: driver.get(prop.getProperty("registrationUrl"));
        // Otherwise, click a "Register" link from the login page if BaseClass lands you there.
        // Assuming BaseClass lands on Login, we might need to click "Register" first.
        // For this example, let's assume the BaseClass baseUrl is the Login page.
        
        // Note: You might need to add a "clickRegister()" method in LoginPage if BaseClass loads Login first.
        // Here, we assume the test starts on the Registration page or we navigate directly.
        
        // Let's assume we navigate directly for simplicity, or add logic in BaseClass
        // driver.get("https://app.getcalley.com/Registration.aspx"); 
        
        // If you are already on the login page and need to click "Register":
        // new LoginPage(driver).clickRegisterLink(); 

        RegistrationPage regPage = new RegistrationPage(driver);

        // 2. Generate unique data to avoid "User already exists" errors
        String timestamp = String.valueOf(System.currentTimeMillis());
        String name = "Test User " + timestamp;
        String email = "testuser" + timestamp + "@example.com";
        String phone = "999999999" + timestamp.substring(timestamp.length() - 3);
    }}
       