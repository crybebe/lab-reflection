package ua.lab.validation.model;

import ua.lab.validation.annotation.Format;
import ua.lab.validation.annotation.Length;
import ua.lab.validation.annotation.Range;
import ua.lab.validation.annotation.Required;
import ua.lab.validation.annotation.Severity;

/** Модель 2: товар. */
public class Product {

    @Required(message = "Назва товару обов'язкова")
    @Length(max = 50, message = "Назва довша за 50 символів")
    private final String title;

    @Required
    @Format(regex = Patterns.SKU, message = "SKU має вигляд ABC-1234")
    private final String sku;

    @Range(min = 0.01, max = 1_000_000, message = "Ціна має бути від 0.01 до 1 000 000")
    private final Double price;

    @Range(min = 0, max = 10_000, severity = Severity.WARNING, message = "Незвичний залишок на складі")
    private final Integer stock;

    public Product(String title, String sku, Double price, Integer stock) {
        this.title = title;
        this.sku = sku;
        this.price = price;
        this.stock = stock;
    }
}
