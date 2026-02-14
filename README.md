# NotifyHub - Notification System - Design Patterns Implementation

A comprehensive Java project demonstrating 7 different design patterns using a notification system as the example domain.

## Project Overview

**NotifyHub** is an educational project that showcases industry-standard design patterns applied to a real-world notification system. The project demonstrates how each pattern solves specific design problems and promotes maintainability, extensibility, and code reuse.

## Project Structure

```
NotifyHub/
├── src/
│   └── com/
│       └── notifyhub/
│           ├── Main.java                    # Main demonstration class
│           │
│           ├── strategy/                    # Strategy Pattern
│           │   ├── NotificationStrategy.java
│           │   ├── EmailStrategy.java
│           │   ├── SMSStrategy.java
│           │   ├── PushStrategy.java
│           │   ├── SlackStrategy.java
│           │   └── NotificationContext.java
│           │
│           ├── observer/                    # Observer Pattern
│           │   ├── Observer.java
│           │   ├── Subject.java
│           │   ├── NotificationEvent.java
│           │   ├── NotificationSubject.java
│           │   ├── EmailObserver.java
│           │   ├── SMSObserver.java
│           │   ├── PushObserver.java
│           │   └── LogObserver.java
│           │
│           ├── decorator/                   # Decorator Pattern
│           │   ├── NotificationComponent.java
│           │   ├── BaseNotification.java
│           │   ├── SimpleNotification.java
│           │   ├── NotificationDecorator.java
│           │   ├── EncryptionDecorator.java
│           │   ├── LoggingDecorator.java
│           │   ├── RetryDecorator.java
│           │   ├── CompressionDecorator.java
│           │   └── PriorityDecorator.java
│           │
│           ├── factory/                     # Factory Pattern
│           │   ├── NotificationType.java
│           │   ├── Notification.java
│           │   ├── NotificationFactory.java
│           │   ├── EmailNotification.java
│           │   ├── SMSNotification.java
│           │   ├── PushNotification.java
│           │   ├── SlackNotification.java
│           │   ├── EmailNotificationFactory.java
│           │   ├── SMSNotificationFactory.java
│           │   ├── PushNotificationFactory.java
│           │   ├── SlackNotificationFactory.java
│           │   └── NotificationFactoryProvider.java
│           │
│           ├── builder/                     # Builder Pattern
│           │   ├── NotificationBuilder.java
│           │   └── BuiltNotification.java
│           │
│           ├── singleton/                   # Singleton Pattern
│           │   └── NotificationServiceManager.java
│           │
│           └── adapter/                     # Adapter Pattern
│               ├── LegacyEmailService.java
│               ├── LegacySMSService.java
│               ├── LegacyWebhookService.java
│               ├── LegacyEmailServiceImpl.java
│               ├── LegacySMSServiceImpl.java
│               ├── LegacyWebhookServiceImpl.java
│               ├── ModernNotificationChannel.java
│               ├── EmailServiceAdapter.java
│               ├── SMSServiceAdapter.java
│               └── WebhookServiceAdapter.java
│
├── bin/                                     # Compiled classes
├── build.bat                                # Windows build script
├── build.sh                                 # Linux/Mac build script
├── run.bat                                  # Windows run script
├── run.sh                                   # Linux/Mac run script
└── README.md                                # This file
```

## Design Patterns Implemented

### 1. STRATEGY PATTERN (`com.notifyhub.strategy`)
**Purpose:** Define a family of algorithms, encapsulate each one, and make them interchangeable.

**Key Components:**
- `NotificationStrategy` - Interface for different strategies
- `EmailStrategy`, `SMSStrategy`, `PushStrategy`, `SlackStrategy` - Concrete strategies
- `NotificationContext` - Context that uses a strategy

**Benefits:**
- Allows runtime selection of algorithms
- Eliminates conditional logic
- Easy to add new strategies without modifying existing code

**Example:**
```java
NotificationContext context = new NotificationContext(new EmailStrategy());
context.sendNotification("Welcome", "Welcome to our system", "user@example.com");

context.setStrategy(new SMSStrategy());
context.sendNotification("Verification", "Your code is 123456", "+1234567890");
```

---

### 2. OBSERVER PATTERN (`com.notifyhub.observer`)
**Purpose:** Define a one-to-many dependency between objects so that when one object changes state, all dependents are notified automatically.

**Key Components:**
- `Observer` - Interface for observers
- `Subject` - Manages observers and notifies them
- `NotificationSubject` - Concrete subject implementation
- Multiple observer implementations (Email, SMS, Push, Log)

**Benefits:**
- Loose coupling between objects
- Dynamic subscription/unsubscription
- One-to-many relationships easily maintained
- Promotes separation of concerns

**Example:**
```java
NotificationSubject subject = new NotificationSubject();
Observer emailObs = new EmailObserver("admin@example.com");
subject.attach(emailObs);

NotificationEvent event = new NotificationEvent("Alert", "Critical issue", "ALERT");
subject.notifyAllObservers(event);
```

---

### 3. DECORATOR PATTERN (`com.notifyhub.decorator`)
**Purpose:** Attach additional responsibilities to an object dynamically, providing a flexible alternative to subclassing.

**Key Components:**
- `NotificationComponent` - Interface for components
- `SimpleNotification` - Base notification
- Abstract `NotificationDecorator` - Base decorator class
- Concrete decorators: `EncryptionDecorator`, `LoggingDecorator`, `RetryDecorator`, `CompressionDecorator`, `PriorityDecorator`

**Benefits:**
- More flexible than inheritance
- Responsibilities can be combined in various ways
- Single Responsibility Principle - each decorator handles one concern
- Open/Closed Principle - open for extension, closed for modification

**Example:**
```java
NotificationComponent notification = new SimpleNotification("Title", "Message", "user@example.com");
notification = new EncryptionDecorator(notification);
notification = new LoggingDecorator(notification);
notification = new PriorityDecorator(notification, "HIGH");
notification.send();
```

---

### 4. FACTORY PATTERN (`com.notifyhub.factory`)
**Purpose:** Define an interface for creating objects, but let subclasses decide which class to instantiate.

**Key Components:**
- `Notification` - Interface for notification objects
- Concrete implementations: `EmailNotification`, `SMSNotification`, `PushNotification`, `SlackNotification`
- `NotificationFactory` - Factory interface
- Concrete factories for each notification type
- `NotificationFactoryProvider` - Provider for creating notifications

**Benefits:**
- Decouples object creation from usage
- Centralized object creation logic
- Easy to add new notification types
- Follows Dependency Inversion Principle

**Example:**
```java
Notification notification = NotificationFactoryProvider.createNotification(
    NotificationType.EMAIL,
    "Welcome",
    "Hello",
    "user@example.com"
);
notification.send();
```

---

### 5. BUILDER PATTERN
**Purpose:** Separate the construction of a complex object from its representation, allowing the same construction process to create different representations.

**Files:**
- `NotificationBuilder.java` - Builder class with fluent interface
- `BuiltNotification.java` - The complex object being built
- `BuilderPattern.java` - Demo class

**Benefits:**
- Makes constructing complex objects more readable
- Fluent interface improves code readability
- Handles optional parameters elegantly
- Separates construction logic from representation

**Example:**
```java
BuiltNotification notification = new NotificationBuilder()
    .title("Critical Alert")
    .message("System down")
    .recipient("admin@company.com")
    .priority("CRITICAL")
    .addChannel("EMAIL")
    .addChannel("SMS")
    .withEncryption(true)
    .withLogging(true)
    .build();

notification.send();
```

---

### 6. SINGLETON PATTERN
**Purpose:** Ensure a class has only one instance and provide a global point of access to it.

**Files:**
- `NotificationServiceManager.java` - Singleton service manager with thread-safe getInstance()
- `SingletonPattern.java` - Demo class

**Benefits:**
- Guarantees single instance
- Provides global access point
- Thread-safe implementation
- Useful for resource managers and services

**Example:**
```java
NotificationServiceManager service1 = NotificationServiceManager.getInstance();
NotificationServiceManager service2 = NotificationServiceManager.getInstance();
assert service1 == service2; // true - same instance

service1.sendNotification("Title", "Message", "user@example.com");
```

---

### 7. ADAPTER PATTERN
**Purpose:** Convert the interface of a class into another interface clients expect. Allows classes with incompatible interfaces to work together.

**Files:**
- `LegacyEmailService.java`, `LegacySMSService.java`, `LegacyWebhookService.java` - Legacy interfaces
- `LegacyEmailServiceImpl.java`, `LegacySMSServiceImpl.java`, `LegacyWebhookServiceImpl.java` - Legacy implementations
- `ModernNotificationChannel.java` - Modern target interface
- `EmailServiceAdapter.java`, `SMSServiceAdapter.java`, `WebhookServiceAdapter.java` - Adapter classes
- `AdapterPattern.java` - Demo class

**Benefits:**
- Integrates legacy code with modern systems
- Makes incompatible interfaces compatible
- Reduces coupling between systems
- Improves code reusability

**Example:**
```java
LegacyEmailService legacyService = new LegacyEmailServiceImpl();
ModernNotificationChannel adapter = new EmailServiceAdapter(legacyService);
adapter.send("Title", "Message", "user@example.com");
```

---

## Usage

### Compilation

**Windows:**
```bash
build.bat
```

**Linux/Mac:**
```bash
bash build.sh
```

**Manual Compilation:**
```bash
mkdir -p bin
cd src
javac -d ../bin *.java
cd ..
```

### Running the Demo

**Using compiled classes:**
```bash
java -cp bin Main
```

**Or from src directory:**
```bash
cd src
javac *.java
java Main
```

## Pattern Comparison

| Pattern | Use Case | Complexity | Flexibility |
|---------|----------|-----------|------------|
| Strategy | Runtime algorithm selection | Low | High |
| Observer | Event handling, pub-sub | Medium | High |
| Decorator | Adding behavior dynamically | Medium | High |
| Factory | Object creation abstraction | Medium | High |
| Builder | Complex object construction | Medium | High |
| Singleton | Global resource access | Low | Low |
| Adapter | Legacy code integration | Low | Medium |

## Best Practices

1. **Use Strategy** when you have multiple algorithms and want to select at runtime
2. **Use Observer** for event-driven systems and loose coupling
3. **Use Decorator** for flexible feature combinations without subclass explosion
4. **Use Factory** to abstract object creation
5. **Use Builder** for complex objects with many optional parameters
6. **Use Singleton** sparingly - prefer dependency injection
7. **Use Adapter** to integrate incompatible interfaces

## Key Design Principles Applied

- **SOLID Principles**: Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, Dependency Inversion
- **Composition over Inheritance**: Patterns use composition to achieve flexibility
- **Separation of Concerns**: Each pattern separates different responsibilities
- **Loose Coupling**: Patterns reduce dependencies between components
- **High Cohesion**: Related functionality is grouped together

## File Organization

The project uses a clean **single-class-per-file** organization following Java best practices:

### Pattern Implementation Files
Each design pattern is organized with separate files for:
- **Interfaces** - Define contracts for components
- **Concrete Implementations** - Implement the interfaces
- **Demo Classes** - Demonstrate pattern usage (e.g., `StrategyPattern.java`, `ObserverPattern.java`)

This structure makes the codebase:
- Easy to navigate and understand
- Simple to maintain and extend
- Following Java conventions (one public class per file)
- IDE-friendly with clear class-to-file mapping

## Project Artifacts

### Source Files (src/)
- **50+ Java source files** - one class per file
- Clean, well-documented code
- All 7 design patterns integrated
- Approximately 2,000+ lines of code

### Compiled Files (bin/)
- 50+ compiled .class files
- Ready for execution
- Generated from source during build process

## Running the Application

The main program demonstrates all 7 patterns sequentially:

1. **Strategy Pattern** - Shows runtime algorithm selection
2. **Observer Pattern** - Demonstrates pub-sub messaging
3. **Decorator Pattern** - Shows dynamic behavior addition
4. **Factory Pattern** - Illustrates object creation abstraction
5. **Builder Pattern** - Demonstrates complex object construction
6. **Singleton Pattern** - Shows global instance management
7. **Adapter Pattern** - Illustrates legacy system integration

Each section provides detailed output showing the pattern in action.

## Author Notes

This project demonstrates how design patterns can be applied to a realistic domain (notification system). Each pattern solves specific problems and promotes maintainability, extensibility, and code reuse.

The notification system is a perfect domain for learning patterns because:
- Multiple notification types (Email, SMS, Push, Slack, etc.)
- Complex configurations (priorities, channels, retry logic)
- Need for extensibility (adding new notification types)
- Integration with legacy systems
- Event-driven nature

## Learning Outcomes

After studying this project, you will understand:
- How each design pattern works in practice
- When to use each pattern
- How patterns promote clean, maintainable code
- Real-world application of design principles
- How to extend and customize existing patterns

