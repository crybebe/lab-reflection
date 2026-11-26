package ua.lab.validation;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import ua.lab.validation.annotation.Format;
import ua.lab.validation.annotation.Length;
import ua.lab.validation.annotation.Range;
import ua.lab.validation.annotation.Required;

/** Валідатор на основі рефлексії: читає анотації полів під час виконання. */
public final class Validator {

    public ValidationReport validate(Object target) {
        return validate(target, target.getClass().getSimpleName());
    }

    public ValidationReport validate(Object target, String label) {
        List<Violation> result = new ArrayList<>();
        Class<?> type = target.getClass();

        for (Field field : type.getDeclaredFields()) {
            field.setAccessible(true);
            Object value = read(field, target);
            String cls = type.getSimpleName();

            Required required = field.getAnnotation(Required.class);
            if (required != null && isEmpty(value)) {
                result.add(new Violation(cls, field.getName(), value, "Required",
                        required.severity(), required.message()));
            }
            if (value == null) {
                continue; // решта правил застосовується лише до заповнених полів
            }

            Range range = field.getAnnotation(Range.class);
            if (range != null) {
                if (!(value instanceof Number number)) {
                    throw new IllegalStateException("@Range застосовано до нечислового поля " + cls + "." + field.getName());
                }
                double d = number.doubleValue();
                if (d < range.min() || d > range.max()) {
                    result.add(new Violation(cls, field.getName(), value, "Range", range.severity(),
                            range.message() + " [" + num(range.min()) + " .. " + upper(range.max()) + "]"));
                }
            }

            Format format = field.getAnnotation(Format.class);
            if (format != null) {
                if (!(value instanceof CharSequence text)) {
                    throw new IllegalStateException("@Format застосовано до нетекстового поля " + cls + "." + field.getName());
                }
                if (!Pattern.matches(format.regex(), text)) {
                    result.add(new Violation(cls, field.getName(), value, "Format",
                            format.severity(), format.message()));
                }
            }

            Length length = field.getAnnotation(Length.class);
            if (length != null) {
                if (!(value instanceof CharSequence text)) {
                    throw new IllegalStateException("@Length застосовано до нетекстового поля " + cls + "." + field.getName());
                }
                int len = text.length();
                if (len < length.min() || len > length.max()) {
                    result.add(new Violation(cls, field.getName(), value, "Length", length.severity(),
                            length.message() + " (довжина " + len + ")"));
                }
            }
        }
        return new ValidationReport(label, result);
    }

    private static Object read(Field field, Object target) {
        try {
            return field.get(target);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Не вдалося прочитати поле " + field.getName(), e);
        }
    }

    private static boolean isEmpty(Object value) {
        return value == null || (value instanceof CharSequence cs && cs.toString().isBlank());
    }

    private static String num(double d) {
        return d == Math.rint(d) && Math.abs(d) < 1e15 ? String.valueOf((long) d) : String.valueOf(d);
    }

    private static String upper(double d) {
        return d == Double.MAX_VALUE ? "∞" : num(d);
    }
}
