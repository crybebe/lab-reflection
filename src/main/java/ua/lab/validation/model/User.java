package ua.lab.validation.model;

import ua.lab.validation.annotation.Format;
import ua.lab.validation.annotation.Length;
import ua.lab.validation.annotation.Range;
import ua.lab.validation.annotation.Required;

/** Модель 1: користувач. */
public class User {

    @Required(message = "Ім'я користувача обов'язкове")
    @Length(min = 2, max = 30, message = "Ім'я має містити від 2 до 30 символів")
    private final String name;

    @Required
    @Format(regex = Patterns.EMAIL, message = "Email має неправильний формат")
    private final String email;

    @Range(min = 18, max = 120, message = "Вік має бути від 18 до 120 років")
    private final Integer age;

    public User(String name, String email, Integer age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }
}
