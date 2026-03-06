package com.gr.automation.tests;

import com.gr.automation.base.BaseTest;
import com.gr.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleTest extends BaseTest {

    @Test
    public void validateEmailField() {

        LoginPage loginPage = new LoginPage();

        Assert.assertTrue(
                loginPage.isEmailDisplayed(),
                "Email field is not visible"
        );
    }
}