# Mediator Pattern
Core idea: centralizes communication between objects so they don’t talk to each other directly

### The Problem
Without Mediator pattern:

Button → Dialog → TextBox → Checkbox → Label

Everything is tightly connected: each component knows about others, changes become hard, spaghetti dependencies form.

### Solution: All components communicate via a central mediator.
```
                         ┌──────────────────────────┐
                         │    <<interface>>         │
                         │      ChatMediator        │
                         │──────────────────────────│
                         │ + sendMessage(msg, user) │
                         │ + addUser(user)          │
                         └───────────▲──────────────┘
                                     │ implements
                                     │
                         ┌───────────┴──────────────┐
                         │        ChatRoom          │
                         │   (Concrete Mediator)    │
                         │──────────────────────────│
                         │ - users: List<User>      │
                         │ + sendMessage()          │
                         │ + addUser()              │
                         └───────────┬──────────────┘
                                     │
                 ┌───────────────────┼───────────────────┐
                 │                   │                   │
                 ▼                   ▼                   ▼
        ┌────────────────┐  ┌────────────────┐  ┌────────────────┐
        │   ChatUser     │  │   ChatUser     │  │   ChatUser     │
        │   (Alice)      │  │    (Bob)       │  │  (Charlie)     │
        │────────────────│  │────────────────│  │────────────────│
        │ - mediator     │  │ - mediator     │  │ - mediator     │
        │ - name         │  │ - name         │  │ - name         │
        │ + send()       │  │ + send()       │  │ + send()       │
        │ + receive()    │  │ + receive()    │  │ + receive()    │
        └───────┬────────┘  └───────┬────────┘  └───────┬────────┘
                │                   │                   │
                └─────────── communicates ONLY via ─────┘
                            ChatRoom (Mediator)
```
```
        Alice.send("Hello")
        │
        ▼
        ChatRoom.sendMessage("Hello", Alice)
        │
        ├──► Bob.receive("Hello")
        │
        └──► Charlie.receive("Hello")
```