package ua.lab.validation.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Довжина рядка має лежати в межах [min; max]. За замовчуванням порушення — лише попередження. */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Length {
    int min() default 0;

    int max() default Integer.MAX_VALUE;

    String message() default "Некоректна довжина тексту";

    Severity severity() default Severity.WARNING;
}
