package com.gr.automation.driver.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.AppiumDriver;

import java.net.URL;

public class AndroidDriverFactory {

    public static AppiumDriver createDriver() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName(System.getProperty("DEVICE_NAME", "AndroidDevice"));
        options.setApp("E:/grid-consumer-qa.apk"); // change path

        return new AndroidDriver(
                new URL("http://127.0.0.1:4723"),
                options
        );
    }
}