package com.calley.pompages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CSVUploadPage {
    WebDriver driver;

    @FindBy(xpath = "//input[contains(@id, 'txtListName')]") WebElement listName;
    @FindBy(xpath = "//select[contains(@id, 'ddlAgents')]") WebElement agentSelect;
    @FindBy(xpath = "//input[@type='file']") WebElement fileInput;
    @FindBy(xpath = "//button[contains(text(), 'Map Fields')]") WebElement mapFieldsBtn;
    @FindBy(xpath = "//button[contains(text(), 'Import')]") WebElement importBtn;

    public CSVUploadPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void uploadCallList(String listNameText, String agentNameToSelect, String filePath) {
        listName.sendKeys(listNameText);
        
        Select select = new Select(agentSelect);
        select.selectByVisibleText(agentNameToSelect);
        
        fileInput.sendKeys(filePath);
        
        // Click Map Fields (if required by your UI flow)
        mapFieldsBtn.click(); 
        
        // Click Import
        importBtn.click();
    }
}