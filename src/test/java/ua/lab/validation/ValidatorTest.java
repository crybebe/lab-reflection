package ua.lab.validation;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.junit.jupiter.api.Test;
import ua.lab.validation.annotation.Length;
import ua.lab.validation.annotation.Range;
import ua.lab.validation.annotation.Required;
import ua.lab.validation.annotation.Severity;
import ua.lab.validation.model.Order;
import ua.lab.validation.model.Product;
import ua.lab.validation.model.User;

class ValidatorTest {

    private final Validator validator = new Validator();

    static class WrongUsage {
        @Range(min = 1, max = 5)
        private final String text = "abc";
    }

    @Test
    void validObjectHasNoViolations() {
        ValidationReport r = validator.validate(new User("Олена", "olena@example.com", 29));
        assertTrue(r.isValid());
        assertTrue(r.violations().isEmpty());
    }

    @Test
    void requiredFailsOnNull() {
        ValidationReport r = validator.validate(new Order(null, "+380501234567", 10.0, null));
        assertEquals(1, r.errors());
        assertEquals("Required", r.violations().get(0).rule());
    }

    @Test
    void requiredFailsOnBlankString() {
        ValidationReport r = validator.validate(new Product("  ", "LAP-1234", 10.0, 1));
        assertFalse(r.isValid());
        assertTrue(r.violations().stream().anyMatch(v -> v.field().equals("title") && v.rule().equals("Required")));
    }

    @Test
    void rangeFailsBelowMinimum() {
        ValidationReport r = validator.validate(new User("Олена", "olena@example.com", 17));
        assertEquals(1, r.errors());
        assertEquals("age", r.violations().get(0).field());
    }

    @Test
    void rangeFailsAboveMaximum() {
        ValidationReport r = validator.validate(new User("Олена", "olena@example.com", 121));
        assertEquals(1, r.errors());
    }

    @Test
    void rangeBoundariesAreInclusive() {
        assertTrue(validator.validate(new User("Олена", "olena@example.com", 18)).isValid());
        assertTrue(validator.validate(new User("Олена", "olena@example.com", 120)).isValid());
    }

    @Test
    void formatFailsOnInvalidEmail() {
        ValidationReport r = validator.validate(new User("Олена", "olena@", 29));
        assertEquals(1, r.errors());
        assertEquals("Format", r.violations().get(0).rule());
    }

    @Test
    void lengthViolationIsWarningByDefaultAndKeepsObjectValid() {
        ValidationReport r = validator.validate(new User("Я", "ya@example.com", 30));
        assertTrue(r.isValid());
        assertEquals(0, r.errors());
        assertEquals(1, r.warnings());
    }

    @Test
    void customSeverityWarningOnRange() {
        ValidationReport r = validator.validate(new Product("Товар", "ABC-0001", 10.0, 50_000));
        assertTrue(r.isValid());
        assertEquals(1, r.warnings());
        assertEquals(Severity.WARNING, r.violations().get(0).severity());
    }

    @Test
    void nullOptionalFieldsAreSkipped() {
        ValidationReport r = validator.validate(new Order("Іван", null, 10.0, null));
        assertTrue(r.violations().isEmpty());
    }

    @Test
    void annotationDefaultsAndRetention() throws NoSuchMethodException {
        assertEquals(Double.MAX_VALUE, Range.class.getMethod("max").getDefaultValue());
        assertEquals(Severity.ERROR, Required.class.getMethod("severity").getDefaultValue());
        assertEquals(Severity.WARNING, Length.class.getMethod("severity").getDefaultValue());
        assertEquals(RetentionPolicy.RUNTIME, Required.class.getAnnotation(Retention.class).value());
    }

    @Test
    void rangeOnNonNumericFieldThrows() {
        assertThrows(IllegalStateException.class, () -> validator.validate(new WrongUsage()));
    }

    @Test
    void reportCountsErrorsAndWarningsSeparately() {
        ValidationReport r = validator.validate(new Order(null, "0501234567", 0.0, "x".repeat(150)));
        assertEquals(3, r.errors());
        assertEquals(1, r.warnings());
        assertFalse(r.isValid());
    }
}
