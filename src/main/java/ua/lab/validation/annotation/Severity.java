package ua.lab.validation.annotation;

/** Рівень серйозності порушення. */
public enum Severity {
    /** Помилка: об'єкт вважається невалідним. */
    ERROR,
    /** Попередження: об'єкт залишається валідним, але є зауваження. */
    WARNING
}
