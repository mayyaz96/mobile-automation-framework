package com.gr.automation.locators;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface MultiFindBy {

    String androidConsumer() default "";
    String androidEnterprise() default "";
    String ios() default "";
}