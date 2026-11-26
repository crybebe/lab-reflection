package ua.lab.validation.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Рядок має повністю відповідати регулярному виразу. */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Format {
    /** Регулярний вираз (обов'язковий параметр, без значення за замовчуванням). */
    String regex();

    String message() default "Невірний формат значення";

    Severity severity() default Severity.ERROR;
}
