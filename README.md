# Creational Design Patterns – Java

## Overview

This project contains practical implementations of **Creational Design Patterns** in Java.

The objective is to understand how these patterns manage object creation, improve code organization, and provide reusable solutions to common software design problems.

## Implemented Patterns

### 1. Singleton

Ensures that a class has only one instance and provides a global access point to it.

**Key concepts:**
- Private constructor.
- Static instance.
- Lazy Initialization.
- Thread Safety and Synchronization.

### 2. Builder

Simplifies the creation of complex objects by separating the construction process from the final object.

**Key concepts:**
- Nested Builder class.
- Mandatory and optional attributes.
- Method Chaining.
- Default values.

### 3. Factory Method

Defines an interface for creating objects, allowing subclasses to determine which concrete class to instantiate.

**Key concepts:**
- Abstract classes and methods.
- Interfaces and polymorphism.
- Inheritance and method overriding.
- Factory Method.
- Dependency Injection.
- Loose coupling.
- Open/Closed Principle (OCP).

**Practice:** Implementation of a notification system supporting Email, SMS, and WhatsApp channels through concrete notification factories.

## Project Structure

```text
creational-patterns/
├── refactor-apply-singleton-pattern/
│   └── src/
│       ├── main/
│       └── test/
│
├── refactor-apply-builder-pattern/
│   └── src/
│       ├── main/
│       └── test/
│
├── refactor-apply-factory-method-pattern/
│   └── src/
│       ├── main/
│       └── test/
│
└── README.md
```

## Technologies

- Java 25
- Maven
- JUnit 5
- Mockito

## Objective

Learn and apply Creational Design Patterns through practical exercises, understanding their purpose, implementation, advantages, and design trade-offs.