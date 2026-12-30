# Factory Method Design Pattern – Java

## Overview

This project contains a practical implementation of the Factory Method Design Pattern in Java.

The objective is to separate object creation from its usage, allowing subclasses to determine which concrete objects to instantiate while keeping the client code independent of specific implementations.

## Implemented Pattern

### Factory Method

Defines an abstract method for creating objects, delegating the instantiation process to concrete factory classes.

**Key concepts:**
- Abstract classes and methods
- Interfaces and polymorphism
- Inheritance and method overriding
- Factory Method
- Dependency Injection
- Loose coupling
- Open/Closed Principle (OCP)

**Practice:** Implementation of a notification system supporting Email, SMS, and WhatsApp channels through concrete notification factories.

## Project Structure

```text
factory-method/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── factory/
│   │           ├── Notification.java
│   │           ├── EmailNotification.java
│   │           ├── SMSNotification.java
│   │           ├── WhatsAppNotification.java
│   │           ├── NotificationFactory.java
│   │           ├── EmailFactory.java
│   │           ├── SMSFactory.java
│   │           ├── WhatsAppFactory.java
│   │           ├── NotificationService.java
│   │           └── Main.java
│   └── test/
│       └── java/
│           └── factory/
│               └── NotificationServiceTest.java
├── pom.xml
└── README.md
```

## Technologies

- Java 25
- Maven
- JUnit 5
- Mockito

## Testing

Unit tests validate factory behavior, notification creation, and service interactions using JUnit 5 and Mockito.

Run the tests from the project directory:

```bash
mvn clean test
```

## Objective

Understand and apply the Factory Method Design Pattern through a practical Java exercise, learning how to delegate object creation, reduce coupling, and extend software without modifying existing client logic.