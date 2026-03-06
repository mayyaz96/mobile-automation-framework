package com.gr.automation.locators;

import com.gr.automation.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.lang.reflect.Field;

public class CustomPageFactory {

    public static void initElements(Object page) {

        Field[] fields = page.getClass().getDeclaredFields();

        for (Field field : fields) {

            if (field.isAnnotationPresent(MultiFindBy.class)) {

                field.setAccessible(true);

                By by = LocatorResolver.resolve(field);

                WebElement element =
                        DriverManager.getDriver().findElement(by);

                try {
                    field.set(page, element);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}