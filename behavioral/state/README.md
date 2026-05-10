# State Pattern
Core pattern: State = object behaves differently depending on its current state. Instead of if-else checks, you move behavior into separate state classes.

### The Problem
Without State pattern:
```java
if (state == READY) {
    // accept money
} else if (state == HAS_MONEY) {
    // dispense item
} else if (state == OUT_OF_STOCK) {
    // reject
}
```
Large if-else blocks, hard to maintain, logic scattered in one class, violates open/close principle

### Solution: Each state becomes its own class
```
            State Interface
                   │
   ┌───────────────┼───────────────┐
   ▼               ▼               ▼
ReadyState   HasMoneyState   OutOfStockState

           ┌──────────────────────┐
           │    Context           │
           │ (VendingMachine)     │
           │----------------------│
           │ - state              │
           │ + request()          │
           └──────────────────────┘

Each state encapsulates behavior for the context, and may transition the context into another state when appropriate.
```