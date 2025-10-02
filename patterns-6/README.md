# Design Patterns Assignment

## Overview
This project demonstrates the implementation of six different design patterns in Java, showcasing best practices in software engineering including proper logging, exception handling, defensive programming, and performance optimization.

## Language & Requirements
- **Language**: Java
- **Architecture**: Maven-style directory structure
- **Features**: Long-running application with user interaction, no hard-coded infinite loops, comprehensive error handling

## Design Patterns Implemented

### Behavioral Patterns (2 patterns)

#### 1. Observer Pattern - Weather Station
- **Use Case**: Weather monitoring system with multiple display devices
- **Classes**: 
  - `Subject` (interface)
  - `Observer` (interface) 
  - `WeatherStation` (concrete subject)
  - `DisplayDevice` (concrete observer)
- **Location**: `src/com/assignment/designpatterns/behavioral/observer/`
- **Description**: WeatherStation notifies multiple display devices when weather data changes

#### 2. Strategy Pattern - Payment Processing
- **Use Case**: E-commerce payment system supporting multiple payment methods
- **Classes**:
  - `PaymentStrategy` (interface)
  - `CardPaymentStrategy`, `UpiPaymentStrategy`, `WalletPaymentStrategy` (concrete strategies)
  - `PaymentProcessor` (context)
- **Location**: `src/com/assignment/designpatterns/behavioral/strategy/`
- **Description**: Dynamically switch between different payment processing algorithms

### Creational Patterns (2 patterns)

#### 3. Singleton Pattern - Configuration Manager
- **Use Case**: Application configuration management
- **Classes**: `ConfigurationManager`
- **Location**: `src/com/assignment/designpatterns/creational/singleton/`
- **Description**: Thread-safe lazy initialization singleton for managing application settings

#### 4. Factory Method Pattern - Notification System
- **Use Case**: Multi-channel notification system
- **Classes**:
  - `Notification` (interface)
  - `EmailNotification`, `SMSNotification` (concrete products)
  - `NotificationFactory` (factory)
- **Location**: `src/com/assignment/designpatterns/creational/factory/`
- **Description**: Create notification objects without specifying exact classes

### Structural Patterns (3 patterns)

#### 5. Adapter Pattern - Legacy Sensor Integration
- **Use Case**: Integrating legacy temperature sensor with modern system
- **Classes**:
  - `LegacySensor` (adaptee)
  - `TemperatureSensor` (target interface)
  - `LegacySensorAdapter` (adapter)
- **Location**: `src/com/assignment/designpatterns/structural/adapter/`
- **Description**: Convert Fahrenheit readings from legacy sensor to Celsius for modern system

#### 6. Decorator Pattern - Message Enhancement
- **Use Case**: Adding features like encryption and logging to message sending
- **Classes**:
  - `MessageSender` (component interface)
  - `BasicMessageSender` (concrete component)
  - `MessageSenderDecorator` (base decorator)
  - `EncryptedMessageSenderDecorator`, `LoggedMessageSenderDecorator` (concrete decorators)
- **Location**: `src/com/assignment/designpatterns/structural/decorator/`
- **Description**: Dynamically add responsibilities to message sending functionality

#### 7. Facade Pattern - Home Automation System
- **Use Case**: Simplifying complex smart home subsystem interactions
- **Classes**:
  - `HomeAutomationFacade` (facade)
  - `LightingSystem`, `SecuritySystem`, `ClimateSystem`, `EntertainmentSystem` (subsystems)
- **Location**: `src/com/assignment/designpatterns/structural/facade/`
- **Description**: Provides simple interface to control complex home automation scenarios

## Project Structure

```
src/com/assignment/designpatterns/
├── Main.java                           # Application entry point
├── behavioral/
│   ├── observer/                       # Observer pattern implementation
│   │   ├── Subject.java
│   │   ├── Observer.java
│   │   ├── WeatherStation.java
│   │   └── DisplayDevice.java
│   └── strategy/                       # Strategy pattern implementation
│       ├── PaymentStrategy.java
│       ├── CardPaymentStrategy.java
│       ├── UpiPaymentStrategy.java
│       ├── WalletPaymentStrategy.java
│       └── PaymentProcessor.java
├── creational/
│   ├── singleton/                      # Singleton pattern implementation
│   │   └── ConfigurationManager.java
│   └── factory/                        # Factory pattern implementation
│       ├── Notification.java
│       ├── EmailNotification.java
│       ├── SMSNotification.java
│       └── NotificationFactory.java
├── structural/
│   ├── adapter/                        # Adapter pattern implementation
│   │   ├── LegacySensor.java
│   │   ├── TemperatureSensor.java
│   │   └── LegacySensorAdapter.java
│   └── decorator/                      # Decorator pattern implementation
│       ├── MessageSender.java
│       ├── BasicMessageSender.java
│       ├── MessageSenderDecorator.java
│       ├── EncryptedMessageSenderDecorator.java
│       └── LoggedMessageSenderDecorator.java
├── util/
│   └── RetryUtil.java                  # Utility for transient error handling
├── utils/
│   └── ConsoleMenu.java                # Interactive console interface
└── structural/
    └── facade/                         # Facade pattern implementation
        ├── HomeAutomationFacade.java
        ├── LightingSystem.java
        ├── SecuritySystem.java
        ├── ClimateSystem.java
        └── EntertainmentSystem.java
```

## Key Features

### Gold Standard Implementations

1. **Logging Mechanism**: Uses `java.util.logging` throughout all classes
2. **Exception Handling**: Comprehensive try-catch blocks with proper error propagation
3. **Transient Error Handling**: `RetryUtil` class implements exponential backoff retry logic
4. **Defensive Programming**: Input validation, null checks, and boundary condition handling
5. **Performance Optimization**: 
   - Thread-safe implementations using `CopyOnWriteArrayList`
   - Volatile variables for thread safety
   - Efficient resource management

### Application Flow Control

- **No Hard-coded Loops**: Uses `volatile boolean running` flag instead of `while(true)`
- **Graceful Shutdown**: Proper cleanup of threads and resources
- **User-Controlled Execution**: Application runs until user chooses to exit

## How to Run

### Prerequisites
- Java 8 or higher
- No external dependencies required

### Compilation and Execution

1. **Navigate to project root**:
   ```bash
   cd pattern-1
   ```

2. **Compile the project**:
   ```bash
   # On Windows PowerShell:
   javac -d . (Get-ChildItem -Path "src" -Filter "*.java" -Recurse).FullName
   
   # On Linux/Mac:
   find src -name "*.java" | xargs javac -d .
   ```

3. **Run the application**:
   ```bash
   java com.assignment.designpatterns.Main
   ```

### Using the Interactive Menu

The application presents a console menu with the following options:

1. **Observer Demo**: Start/stop live weather updates (controlled by user input)
2. **Strategy Demo**: Demonstrates different payment processing strategies
3. **Factory Demo**: Creates and sends different types of notifications
4. **Singleton Demo**: Displays and modifies configuration settings
5. **Decorator Demo**: Sends messages with encryption and logging decorators
6. **Facade Demo**: Control smart home scenarios with simplified interface

Type `exit`, `q`, or `quit` to terminate the application.

## Design Principles Applied

- **Single Responsibility Principle**: Each class has a single, well-defined purpose
- **Open/Closed Principle**: Classes are open for extension but closed for modification
- **Dependency Inversion**: High-level modules don't depend on low-level modules
- **Interface Segregation**: Clients depend only on interfaces they use
- **Liskov Substitution**: Derived classes are substitutable for their base classes

## Error Handling Strategy

1. **Input Validation**: All user inputs and method parameters are validated
2. **Graceful Degradation**: System continues operating even when individual components fail
3. **Retry Logic**: Transient failures are handled with exponential backoff
4. **Comprehensive Logging**: All errors are logged with appropriate severity levels
5. **Resource Cleanup**: Proper cleanup of threads, connections, and other resources

## Thread Safety

- **Singleton**: Double-checked locking pattern for thread-safe lazy initialization
- **Observer**: `CopyOnWriteArrayList` for thread-safe observer collection
- **Volatile Variables**: Used for flags and shared state between threads
- **Synchronized Methods**: Where necessary for atomic operations

This implementation demonstrates enterprise-grade Java development practices suitable for production environments.