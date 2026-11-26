package ua.lab.validation;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import ua.lab.validation.annotation.Format;
import ua.lab.validation.annotation.Length;
import ua.lab.validation.annotation.Range;
import ua.lab.validation.annotation.Required;
import ua.lab.validation.model.Order;
import ua.lab.validation.model.Product;
import ua.lab.validation.model.User;

public class Main {

    public static void main(String[] args) {
        printAnnotationInfo();
        printValidationReports();
    }

    // ---------- Завдання 1: інспекція анотацій (retention, target, значення за замовчуванням) ----------
    static void printAnnotationInfo() {
        System.out.println("=== Завдання 1: власні анотації ===");
        for (Class<?> a : List.of(Required.class, Range.class, Format.class, Length.class)) {
            Retention retention = a.getAnnotation(Retention.class);
            Target target = a.getAnnotation(Target.class);
            System.out.printf("@%s  retention=%s, target=%s%n", a.getSimpleName(),
                    retention.value(), Arrays.toString(target.value()));
            Method[] elements = a.getDeclaredMethods();
            Arrays.sort(elements, Comparator.comparing(Method::getName));
            for (Method m : elements) {
                System.out.printf("    %-9s %-10s за замовчуванням: %s%n",
                        m.getName(), m.getReturnType().getSimpleName(), describe(m.getDefaultValue()));
            }
        }
        System.out.println();
    }

    private static String describe(Object def) {
        if (def == null) {
            return "<немає, параметр обов'язковий>";
        }
        if (def.equals(Double.MAX_VALUE)) {
            return "Double.MAX_VALUE";
        }
        if (def.equals(Integer.MAX_VALUE)) {
            return "Integer.MAX_VALUE";
        }
        return def instanceof String ? "\"" + def + "\"" : String.valueOf(def);
    }

    // ---------- Завдання 2-3: валідація та звіт ----------
    static void printValidationReports() {
        System.out.println("=== Завдання 2-3: валідація через рефлексію та звіт ===");
        Validator validator = new Validator();

        List<ValidationReport> reports = List.of(
                validator.validate(new User("Олена", "olena@example.com", 29), "User #1 (коректний)"),
                validator.validate(new User(null, "olena@", 15), "User #2 (з помилками)"),
                validator.validate(new User("Я", "ya@example.com", 30), "User #3 (лише попередження)"),
                validator.validate(new Product("Ноутбук", "LAP-1234", 25999.99, 15), "Product #1 (коректний)"),
                validator.validate(new Product("", "lap-12", -5.0, 50_000), "Product #2 (з помилками)"),
                validator.validate(new Order("Іван", "+380501234567", 1500.0, "Доставка зранку"), "Order #1 (коректний)"),
                validator.validate(new Order(null, "0501234567", 0.0, "Дуже довгий коментар. ".repeat(6)), "Order #2 (з помилками)"));

        reports.forEach(r -> System.out.println(r.toText()));

        long objects = reports.size();
        long valid = reports.stream().filter(ValidationReport::isValid).count();
        long errors = reports.stream().mapToLong(ValidationReport::errors).sum();
        long warnings = reports.stream().mapToLong(ValidationReport::warnings).sum();

        System.out.println("=== Підсумок ===");
        System.out.printf("Перевірено об'єктів: %d, валідних: %d, невалідних: %d%n", objects, valid, objects - valid);
        System.out.printf("Усього помилок: %d, попереджень: %d%n", errors, warnings);
    }
}
