package com.gr.automation.config;

public class AppConfigManager {

    public static String getAppType() {
        return System.getProperty("APP_TYPE", "consumer");
    }

    public static boolean isConsumer() {
        return getAppType().equalsIgnoreCase("consumer");
    }

    public static boolean isEnterprise() {
        return getAppType().equalsIgnoreCase("enterprise");
    }

    public static String getAndroidPackage() {
        return isConsumer()
                ? "com.globalrescue.consumer"
                : "com.globalrescue.enterprise";
    }
}