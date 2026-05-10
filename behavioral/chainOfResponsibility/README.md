# Chain of Responsibility Pattern
Core idea: Lets you pass requests along a chain of handlers. Upon receiving a request, each handler decides either to process the request or to pass it to the next handler in the chain.

### Example:
Expense Approval System
- TeamLead can approve up to $1,000
- Manager up to $10,000
- Director unlimited
```
                +-------------------+
                |      Handler      |  <<interface>>
                +-------------------+
                | - next: Handler   |
                +-------------------+
                | + setNext()       |
                | + handle(req)     |
                +-------------------+
                          ▲
                          |
        -----------------------------------------
        |                  |                    |
+---------------+  +---------------+   +---------------+
| TeamLead      |  | Manager       |   | Director      |
+---------------+  +---------------+   +---------------+
| + handle()    |  | + handle()    |   | + handle()    |
+---------------+  +---------------+   +---------------+
```