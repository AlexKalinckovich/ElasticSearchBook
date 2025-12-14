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
public @interface GlobalValidationRule {

    /**
     * Lower values run first.
     * Default 10 (Structural/Annotation checks).
     */
    int priority() default 10;

    @AliasFor(annotation = Component.class)
    String value() default "";
}
