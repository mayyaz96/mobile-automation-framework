package com.gr.automation.locators;

import com.gr.automation.config.AppConfigManager;
import com.gr.automation.config.PlatformManager;
import org.openqa.selenium.By;

import java.lang.reflect.Field;

public class LocatorResolver {

    public static By resolve(Field field) {

        MultiFindBy annotation = field.getAnnotation(MultiFindBy.class);

        if (PlatformManager.isAndroid()) {
            if (AppConfigManager.isConsumer())
                return By.id(annotation.androidConsumer());
            else
                return By.id(annotation.androidEnterprise());
        } else {
            return By.xpath(annotation.ios());
        }
    }
}