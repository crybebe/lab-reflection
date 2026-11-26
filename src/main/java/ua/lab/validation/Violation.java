package ua.lab.validation;

import ua.lab.validation.annotation.Severity;

/** Одне порушення правила валідації. */
public record Violation(String className, String field, Object value, String rule,
                        Severity severity, String message) {
}
