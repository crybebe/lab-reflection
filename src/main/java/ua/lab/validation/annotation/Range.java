package ua.lab.validation.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Числове значення має лежати в діапазоні [min; max]. */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Range {
    double min() default 0;

    double max() default Double.MAX_VALUE;

    String message() default "Значення поза допустимим діапазоном";

    Severity severity() default Severity.ERROR;
}
