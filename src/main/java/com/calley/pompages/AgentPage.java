package com.calley.pompages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AgentPage {
    WebDriver driver;

    @FindBy(xpath = "//input[contains(@id, 'txtAgentName')]") WebElement agentName;
    @FindBy(xpath = "//input[contains(@id, 'txtAgentEmail')]") WebElement agentEmail;
    @FindBy(xpath = "//button[contains(text(), 'Add Agent')] | //input[@value='Add Agent']") WebElement addAgentBtn;
    @FindBy(xpath = "//div[contains(text(), 'Agent Added Successfully')]") WebElement successMsg;

    public AgentPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addAgent(String name, String email) {
        agentName.sendKeys(name);
        agentEmail.sendKeys(email);
        addAgentBtn.click();
    }

    public boolean isAgentAdded() {
        return successMsg.isDisplayed();
    }
}