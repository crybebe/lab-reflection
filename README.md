# Лабораторна робота: власні анотації та рефлексія для валідації моделей

Java 17, Maven, JUnit 5.

## Структура
- `annotation/` — власні анотації `@Required`, `@Range`, `@Format`, `@Length` (RetentionPolicy.RUNTIME, значення за замовчуванням) та `Severity`
- `model/` — моделі `User`, `Product`, `Order` з анотованими полями
- `Validator` — валідація через рефлексію (`Field`, `getAnnotation`)
- `ValidationReport`, `Violation` — звіт про помилки та попередження
- `Main` — демонстрація
- `ValidatorTest` — 13 модульних тестів

## Запуск
```
mvn compile exec:java -Dexec.mainClass=ua.lab.validation.Main
mvn test
```
