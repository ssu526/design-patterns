# Command Pattern
Core idea: Instead of calling methods directly, you create objects that represent the action. Client → Invoker → Command → Receiver

Analogy: Think of a TV remote control. You press a button to turn on the TV. The remote control doesn't know how the TV turns on, it just sends a command. The TV(receiver) executes it.

### The Problem
Without command pattern:
```java
light.turnOn();
fan.turnOff();
```
Tightly coupled to receivers, hard to queue actions, hard to undo/redo, hard to log or delay execution

### Example
```
                        ┌─────────────────┐
                        │     Client      │
                        └────────┬────────┘
                                 │
                                 ▼
                        ┌─────────────────┐
                        │  RemoteControl  │  (Invoker)
                        │-----------------│
                        │ - Command cmd   │
                        │ + pressButton() │
                        └────────┬────────┘
                                 │ calls execute()
                                 ▼
                        ┌─────────────────┐
                        │    Command      │(Interface)
                        │-----------------│(Allows the invoker to trea all commands the same way)
                        │ + execute()     │
                        └────────┬────────┘
                                 │
        ┌────────────────────────┴──────────────────────────┐
        │               Concrete commands                   │
        │       Holds reference to the receiver             │ 
        │  Translate execute() into a receiver method call  │
        ▼                                                   ▼
┌─────────────────┐                                 ┌─────────────────┐
│ LightOnCommand  │                                 │ LightOffCommand │
│-----------------│                                 │-----------------│
│ - Light light   │                                 │ - Light light   │
│ + execute()     │                                 │ + execute()     │
└────────┬────────┘                                 └────────┬────────┘
         │                                                   │
         ▼                                                   ▼
        ┌───────────────────────────────────────────────────────┐
        │                      Light                            │
        │ (Receiver, the object that actually performs the work)│
        │-------------------------------------------------------│
        │ + turnOn()                                            │
        │ + turnOff()                                           │
        └───────────────────────────────────────────────────────┘
```