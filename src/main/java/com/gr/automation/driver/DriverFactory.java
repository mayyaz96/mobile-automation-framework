package com.gr.automation.driver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;

import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.URL;
import java.time.Duration;

public class DriverFactory {

    public static AppiumDriver createDriver(String platform,
                                            String deviceName,
                                            String appPath) throws Exception {

        if (platform.equalsIgnoreCase("android")) {
            return createAndroidDriver(deviceName, appPath);
        } else if (platform.equalsIgnoreCase("ios")) {
            return createIOSDriver(deviceName, appPath);
        } else {
            throw new RuntimeException("Invalid platform: " + platform);
        }
    }

    private static AppiumDriver createAndroidDriver(String deviceName,
                                                    String appPath) throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setDeviceName(deviceName);
        options.setAutomationName("UiAutomator2");
        options.setApp(appPath);

        options.setNoReset(true);
        options.setFullReset(false);
        options.setNewCommandTimeout(Duration.ofSeconds(300));

        return new AndroidDriver(
                new URL("http://127.0.0.1:4723"),
                options
        );
    }

    private static AppiumDriver createIOSDriver(String deviceName,
                                                String appPath) throws Exception {

        XCUITestOptions options = new XCUITestOptions();

        options.setPlatformName("iOS");
        options.setDeviceName(deviceName);
        options.setAutomationName("XCUITest");
        options.setApp(appPath);

        options.setNoReset(true);
        options.setFullReset(false);
        options.setNewCommandTimeout(Duration.ofSeconds(300));

        return new IOSDriver(
                new URL("http://127.0.0.1:4723"),
                options
        );
    }
}