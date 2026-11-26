package ua.lab.validation.model;

import ua.lab.validation.annotation.Format;
import ua.lab.validation.annotation.Length;
import ua.lab.validation.annotation.Range;
import ua.lab.validation.annotation.Required;

/** Модель 3: замовлення. */
public class Order {

    @Required(message = "Замовник обов'язковий")
    private final String customer;

    @Format(regex = Patterns.PHONE_UA, message = "Телефон має вигляд +380XXXXXXXXX")
    private final String phone;

    @Range(min = 0.01, message = "Сума замовлення має бути додатною")
    private final Double total;

    @Length(max = 100, message = "Коментар довший за 100 символів")
    private final String comment;

    public Order(String customer, String phone, Double total, String comment) {
        this.customer = customer;
        this.phone = phone;
        this.total = total;
        this.comment = comment;
    }
}
