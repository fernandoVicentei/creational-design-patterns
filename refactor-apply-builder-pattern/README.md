# Practice – Builder Design Pattern

## 1. Overview

Implementation of the **Builder Design Pattern** in Java.

The objective is to simplify the creation of complex objects by separating the construction process from the final object.

## 2. Initial Problem

The `User` class contains several attributes, some mandatory and others optional.

Using multiple constructors to handle different combinations leads to the **Telescoping Constructor Problem**, making the code harder to maintain and understand.

## 3. Builder Implementation

We created a nested `Builder` class to manage object construction.

The implementation uses three main concepts:

- **Mandatory Fields:** provided through the Builder constructor (`name` and `email`).
- **Optional Fields:** configured through individual methods such as `age()`, `phone()` and `address()`.
- **Build Method:** creates and returns the final `User` object.

Example:

```java
User user = new User.Builder("Fernando", "fernando@email.com")
        .age(26)
        .phone("600123456")
        .address("Barcelona")
        .company("Example Company")
        .build();
```

## 4. Key Concepts Learned

- Builder Design Pattern.
- Separation of object construction.
- Nested static classes.
- Private constructors.
- Method Chaining.
- Default values for optional attributes.
- JUnit 5 testing.

## 5. Testing

JUnit 5 tests were implemented to verify:

- Mandatory fields.
- Default values.
- Optional field assignment.
- Boolean value customization.
- Method Chaining.

## 6. Conclusion

This practice demonstrated how the Builder pattern simplifies the creation of objects with multiple attributes.

It improves readability, reduces constructor complexity, and makes object creation easier to maintain.