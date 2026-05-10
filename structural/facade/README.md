# Facade Pattern
Core idea: Facade = a “front door” that hides complexity behind a clean, easy-to-use interface. Instead of interacting with many classes directly, you talk to one object (the facade).

### The Problem
Without Facade, client code interacts with many classes(OrderService, PaymentService, Inventory Service, etc). Client beocmes tightly coupled and messy.

### Solution: One simple interface
```
               Client
                  |
               Facade
                  |
   ---------------------------------
   |            |          |        |
Payment   Inventory   Shipping   Notification
Service     Service     Service      Service
```