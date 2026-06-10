package com.calley.pompages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;

    @FindBy(xpath = "//input[contains(@id, 'txtUser')]") WebElement username;
    @FindBy(xpath = "//input[contains(@id, 'txtPass')]") WebElement password;
    @FindBy(xpath = "//button[contains(text(), 'Login')] | //input[@value='Login']") WebElement loginBtn;
    
    // Verification element (e.g., Welcome message or Dashboard element)
    @FindBy(xpath = "//h1[contains(text(), 'Dashboard')] | //div[contains(@class, 'welcome')]") WebElement dashboardVerification;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login(String user, String pass) {
        username.clear();
        username.sendKeys(user);
        password.clear();
        password.sendKeys(pass);
        loginBtn.click();
    }

    public boolean isLoginSuccessful() {
        return dashboardVerification.isDisplayed();
    }
}