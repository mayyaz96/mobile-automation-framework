package com.gr.automation.driver.mobile;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.AppiumDriver;

import java.net.URL;

public class IOSDriverFactory {

    public static AppiumDriver createDriver() throws Exception {

        XCUITestOptions options = new XCUITestOptions();
        options.setDeviceName(System.getProperty("DEVICE_NAME", "iPhone"));

        return new IOSDriver(
                new URL("http://127.0.0.1:4723"),
                options
        );
    }
}