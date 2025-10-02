# Java Design Patterns & Smart Office Projects

## Overview

This repository contains two independent Java projects demonstrating core software engineering principles, object-oriented design, and well-established design patterns. Each project is self-contained with its own `README.md` for detailed instructions and explanations.

## Projects

### 1. `patterns-6` – Design Patterns Assignment

A console-based Java application showcasing seven fundamental design patterns through practical, real-world use cases.

- Behavioral Patterns: Observer, Strategy
- Creational Patterns: Singleton, Factory
- Structural Patterns: Adapter, Decorator, Facade

These patterns are implemented in scenarios like weather monitoring, payment processing, notification systems, and smart home automation.

See [`patterns-6/README.md`](./patterns-6/README.md) for complete details and usage examples.

### 2. `smart-office-patterns` – Smart Office Facility

A smart office simulation that includes:

- Conference room configuration and booking
- Occupancy detection via sensors
- Automated AC and lighting control
- Booking auto-release for unoccupied rooms

Design Patterns Used:

- Singleton: For managing office configuration
- Observer: For occupancy-triggered actions (lights/AC)
- Command: For flexible room operations (book, cancel, etc.)

See [`smart-office-patterns/README.md`](./smart-office-patterns/README.md) for implementation details and user commands.

## Requirements

- Java 8 or higher
- No external libraries or dependencies
- Command-line interface (CLI) support

## Repository Structure
```
.
├── patterns-6/ # Design Patterns Demo Project
├── smart-office-patterns/ # Smart Office Console Application
└── README.md # Abstract overview (this file)
```
