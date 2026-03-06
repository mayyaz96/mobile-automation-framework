package com.gr.automation.pages;

import com.gr.automation.locators.CustomPageFactory;
import com.gr.automation.locators.MultiFindBy;
import org.openqa.selenium.WebElement;

public class LoginPage {

    public LoginPage() {
        CustomPageFactory.initElements(this);
    }

    @MultiFindBy(
            androidConsumer = "com.globalrescue.consumer:id/email_text",
            androidEnterprise = "com.globalrescue.enterprise:id/email_text",
            ios = "//XCUIElementTypeTextField[@name='email']"
    )
    private WebElement emailField;

    public boolean isEmailDisplayed() {
        return emailField.isDisplayed();
    }
}