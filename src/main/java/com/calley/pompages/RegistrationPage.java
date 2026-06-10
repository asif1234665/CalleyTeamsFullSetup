package com.calley.pompages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage {
    WebDriver driver;
     
    // 🔍 Use XPath for Calley/ASP.NET sites (Dynamic IDs)
    @FindBy(xpath = "//input[contains(@id, 'txtName')]") WebElement nameField;
    @FindBy(xpath = "//input[contains(@id, 'txtEmail')]") WebElement emailField;
   
    @FindBy(xpath = "//input[contains(@id, 'txtPassword')]") WebElement passwordField;
    @FindBy(xpath = "//input[contains(@id, 'txt_mobile')]") WebElement phoneField;
    
    @FindBy(xpath = "//select[contains(@id, 'ddlPlan')]") WebElement planDropdown;
    @FindBy(xpath = "//button[contains(text(), 'Register')] | //input[@value='Register']") WebElement registerBtn;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void registerUser(String name, String email, String phone, String pwd) {
        nameField.sendKeys(name);
        emailField.sendKeys(email);
        passwordField.sendKeys(pwd);
        phoneField.sendKeys(phone);
       
        
        // Select "Calley Teams" plan
        Select select = new Select(planDropdown);
        select.selectByVisibleText("Calley Teams"); 
        
        registerBtn.click();
    }
}