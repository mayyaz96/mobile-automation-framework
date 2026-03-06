package com.gr.automation.config;

import io.github.cdimascio.dotenv.Dotenv;

public class ConfigReader {

    private static Dotenv dotenv = Dotenv.configure()
            .ignoreIfMalformed()
            .ignoreIfMissing()
            .load();

    public static String get(String key) {
        // System property > .env > null
        String value = System.getProperty(key);
        if (value != null) return value;

        value = dotenv.get(key);
        return value;
    }
}