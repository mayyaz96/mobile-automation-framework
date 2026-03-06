package com.gr.automation.base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.options.BaseOptions;
import io.appium.java_client.android.options.UiAutomator2Options;

import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;

import java.net.URL;
import java.time.Duration;

public class BaseTest {

    protected static ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();

    public AppiumDriver getDriver() {
        return driver.get();
    }

    @Parameters({"platform", "deviceName"})
    @BeforeMethod(alwaysRun = true)
    public void setup(@Optional("android") String platform,
                      @Optional("Android Emulator") String deviceName) throws Exception {

        if (platform.equalsIgnoreCase("android")) {

            UiAutomator2Options options = new UiAutomator2Options();

            options.setPlatformName("Android");
            options.setDeviceName(deviceName);
            options.setAutomationName("UiAutomator2");

            // App settings
            options.setApp(System.getProperty("user.dir") + "/apps/app.apk");

            // IMPORTANT for stability
            options.setNoReset(true);
            options.setFullReset(false);
            options.setNewCommandTimeout(Duration.ofSeconds(300));

            driver.set(new AndroidDriver(
                    new URL("http://127.0.0.1:4723"),
                    options
            ));
        }

        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        System.out.println("Driver started successfully");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }

        System.out.println("Driver stopped successfully");
    }
}