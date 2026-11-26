package ua.lab.validation;

import java.util.List;
import ua.lab.validation.annotation.Severity;

/** Звіт про валідацію одного об'єкта. */
public final class ValidationReport {

    private final String subject;
    private final List<Violation> violations;

    public ValidationReport(String subject, List<Violation> violations) {
        this.subject = subject;
        this.violations = List.copyOf(violations);
    }

    public String subject() {
        return subject;
    }

    public List<Violation> violations() {
        return violations;
    }

    public long errors() {
        return violations.stream().filter(v -> v.severity() == Severity.ERROR).count();
    }

    public long warnings() {
        return violations.stream().filter(v -> v.severity() == Severity.WARNING).count();
    }

    /** Об'єкт валідний, якщо немає жодної помилки (попередження допускаються). */
    public boolean isValid() {
        return errors() == 0;
    }

    public String toText() {
        StringBuilder sb = new StringBuilder();
        String status = violations.isEmpty() ? "OK" : (isValid() ? "OK із попередженнями" : "НЕВАЛІДНИЙ");
        sb.append(String.format("Об'єкт: %s -> %s (помилок: %d, попереджень: %d)%n",
                subject, status, errors(), warnings()));
        for (Violation v : violations) {
            sb.append(String.format("  [%-7s] %s.%s = %s | @%s | %s%n",
                    v.severity(), v.className(), v.field(), show(v.value()), v.rule(), v.message()));
        }
        return sb.toString();
    }

    private static String show(Object value) {
        return value instanceof CharSequence ? "\"" + value + "\"" : String.valueOf(value);
    }
}
