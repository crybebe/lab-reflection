package ua.lab.validation.model;

/** Константи регулярних виразів (мають бути compile-time константами для використання в анотаціях). */
public final class Patterns {
    public static final String EMAIL = "[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+";
    public static final String SKU = "[A-Z]{3}-\\d{4}";
    public static final String PHONE_UA = "\\+380\\d{9}";

    private Patterns() {
    }
}
