package com.example.ElasticSearchBook.validator.annotation;

import org.springframework.core.annotation.AliasFor;
import org.springframework.stereotype.Component;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Component
public @interface ValidationRule {

    /**
     * The DTO class this rule validates.
     */
    Class<?> target();

    /**
     * Lower values run first.
     * Default 20 (Business Logic).
     */
    int priority() default 20;

    /**
     * Allows giving the bean a custom name if needed.
     */
    @AliasFor(annotation = Component.class)
    String value() default "";
}
