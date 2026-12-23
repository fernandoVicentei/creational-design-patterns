# Practice – Singleton Design Pattern

## 1. Overview

Implementation of the **Singleton Design Pattern** in Java.

The objective is to ensure that a class has only one instance and provides a global access point to it.

## 2. Initial Problem

Initially, the `AppConfig` class allowed multiple instances:

```java
AppConfig config1 = new AppConfig();
AppConfig config2 = new AppConfig();

System.out.println(config1 == config2); // false
```

Each `new` operation created a different object.

## 3. Singleton Implementation

We applied three main concepts:

- **Private Constructor:** prevents external instantiation.
- **Static Instance:** maintains a shared reference.
- **Public Static Method:** provides access to the instance.

```java
package singleton;

public class AppConfig {

    private static AppConfig INSTANCE = null;

    private AppConfig() {
        System.out.println("Creating AppConfig...");
    }

    public static synchronized AppConfig getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new AppConfig();
        }

        return INSTANCE;
    }

    public void showConfiguration() {
        System.out.println("Application configuration loaded.");
    }
}
```

## 4. Thread Safety

Without synchronization, multiple threads could create separate instances simultaneously, causing a **Race Condition**.

We used `synchronized` to ensure that only one thread at a time can execute the instance creation logic.

A concurrent execution experiment with four threads demonstrated:

- Only one instance is created.
- All threads receive the same instance.
- Removing `synchronized` allowed multiple instances to be created in the experiment.

## 5. Key Concepts Learned

- Singleton Design Pattern.
- Static attributes and methods.
- Private constructors.
- Lazy Initialization.
- Thread Safety and Race Conditions.
- Java `synchronized` keyword.

## 6. Conclusion

This practice demonstrated how to control object creation using the Singleton pattern.

We implemented Lazy Initialization, explored concurrency problems, and used synchronization to protect the unique instance.

We also identified important design trade-offs, such as global state, tight coupling, and testing difficulties.

**Singleton should be used only when a single shared instance is genuinely required.**