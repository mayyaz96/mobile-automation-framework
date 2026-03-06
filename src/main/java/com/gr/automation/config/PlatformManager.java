package com.gr.automation.config;

public class PlatformManager {

    public static String getPlatform() {
        return System.getProperty("PLATFORM", "android");
    }

    public static boolean isAndroid() {
        return getPlatform().equalsIgnoreCase("android");
    }

    public static boolean isIOS() {
        return getPlatform().equalsIgnoreCase("ios");
    }
}