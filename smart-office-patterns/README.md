# Smart Office Facility - Java Console Application

## Overview

This console-based Java application manages a smart office facility with conference room booking, occupancy detection, and automated control of air conditioning and lighting. It demonstrates the use of **Singleton**, **Observer**, and **Command** design patterns following Java best practices.

## Features

### Core Functionality
- **Room Configuration**: Configure office with multiple meeting rooms
- **Room Booking**: Book and cancel conference room reservations
- **Occupancy Detection**: Automatic detection when 2+ people enter a room
- **Automated Controls**: AC and lights automatically turn on/off based on occupancy
- **Auto-Release**: Bookings automatically released if room unoccupied for 5 minutes
- **Room Status**: Check current status of any room

### Design Patterns Implemented

#### 1. Singleton Pattern
- **Class**: `Office`
- **Purpose**: Ensures single instance of office configuration throughout the application
- **Implementation**: Thread-safe double-checked locking

#### 2. Observer Pattern
- **Classes**: `OccupancyObserver`, `LightController`, `ACController`
- **Purpose**: Automatic control of lights and AC based on room occupancy changes
- **Implementation**: Rooms notify observers when occupancy status changes

#### 3. Command Pattern
- **Classes**: All command classes implementing `Command` interface
- **Purpose**: Encapsulates operations for flexible and extensible functionality
- **Implementation**: Each operation (book, cancel, configure) is a separate command

## Project Structure

```
src/main/java/com/smartoffice/
├── Main.java                           # Application entry point
├── core/                              # Core business logic
│   ├── Office.java                    # Singleton office manager
│   ├── Room.java                      # Room entity with occupancy tracking
│   └── Booking.java                   # Booking entity
├── observers/                         # Observer pattern implementation
│   ├── OccupancyObserver.java         # Observer interface
│   ├── LightController.java           # Light control observer
│   └── ACController.java              # AC control observer
├── commands/                          # Command pattern implementation
│   ├── Command.java                   # Command interface
│   ├── CommandResult.java             # Command result wrapper
│   ├── ConfigureRoomsCommand.java     # Room configuration command
│   ├── SetCapacityCommand.java        # Capacity setting command
│   ├── AddOccupantCommand.java        # Occupancy setting command
│   ├── BlockRoomCommand.java          # Room booking command
│   ├── CancelBookingCommand.java      # Booking cancellation command
│   └── RoomStatusCommand.java         # Status query command
└── ui/                               # User interface
    └── ConsoleController.java         # Console interface controller

src/main/resources/
└── logging.properties                 # Logging configuration
```

## How to Run

### Prerequisites
- Java 8 or higher
- Command line access

### Compilation
```bash
javac -d . -cp . src/main/java/com/smartoffice/Main.java src/main/java/com/smartoffice/ui/ConsoleController.java src/main/java/com/smartoffice/core/*.java src/main/java/com/smartoffice/observers/*.java src/main/java/com/smartoffice/commands/*.java
```

### Execution
```bash
java -cp . com.smartoffice.Main
```

## Available Commands

| Command | Syntax | Description |
|---------|--------|-------------|
| Configure Rooms | `Config room count <n>` | Set up office with n meeting rooms |
| Set Capacity | `Config room max capacity <roomId> <capacity>` | Set maximum capacity for a room |
| Book Room | `Block room <roomId> <HH:mm> <durationMinutes>` | Book a room for specified time |
| Cancel Booking | `Cancel room <roomId>` | Cancel existing room booking |
| Set Occupancy | `Add occupant <roomId> <count>` | Set number of people in room |
| Check Status | `Room status <roomId>` | Get current room status |
| Exit | `Exit` | Terminate application |

## Example Usage

```
Config room count 3
Config room max capacity 1 15
Add occupant 1 2
Block room 1 09:00 60
Room status 1
Add occupant 1 0
Cancel room 1
Exit
```

## Expected Outputs

### Positive Cases
- `Config room count 3` → "Office configured with 3 meeting rooms: Room 1, Room 2, Room 3."
- `Add occupant 1 2` → "Room 1 is now occupied by 2 persons. AC and lights turned on."
- `Block room 1 09:00 60` → "Room 1 booked from 09:00 for 60 minutes."

### Negative Cases
- `Block room 1 09:00 60` (already booked) → "Room 1 is already booked during this time. Cannot book."
- `Add occupant 4 2` (non-existent room) → "Room 4 does not exist."
- `Config room max capacity 1 -5` → "Invalid capacity. Please enter a valid positive number."

## Key Features

### Robust Error Handling
- Input validation at all levels
- Graceful handling of invalid commands
- Comprehensive logging system
- Defensive programming practices

### Performance Optimizations
- Thread-safe concurrent operations
- Efficient data structures (ConcurrentHashMap)
- Background scheduling for auto-release functionality
- Resource cleanup on application shutdown

### Logging System
- Configurable logging levels
- Structured log messages with timestamps
- Separate loggers for different components
- Optional file logging support

### Thread Safety
- Thread-safe singleton implementation
- Concurrent collections for room management
- Synchronized access to room state
- Safe observer notification

## Architecture Highlights

### SOLID Principles
- **Single Responsibility**: Each class has a single, well-defined purpose
- **Open/Closed**: Easy to extend with new commands and observers
- **Liskov Substitution**: All implementations properly substitute their interfaces
- **Interface Segregation**: Small, focused interfaces
- **Dependency Inversion**: Depends on abstractions, not concretions

### Best Practices
- Comprehensive JavaDoc documentation
- Consistent naming conventions
- Proper exception handling
- Resource management with try-with-resources
- Immutable value objects where appropriate

## Testing

The application has been thoroughly tested with various scenarios including:
- Room configuration and capacity management
- Booking and cancellation workflows
- Occupancy detection and automated controls
- Error conditions and edge cases
- Concurrent access scenarios

## Future Enhancements

The architecture supports easy addition of:
- User authentication system
- Email/SMS notifications
- Room usage statistics
- Database persistence
- Web-based interface
- Additional room control systems

## License

This project is developed as a programming exercise demonstrating Java best practices and design patterns.