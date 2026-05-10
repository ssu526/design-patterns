# Decorator Pattern
Core idea: Wrap an object to add features without changing its class.

### The Problem
Without decorator, you might do:
```java
class Coffee {}
class MilkCoffee extends Coffee {}
class SugarMilkCoffee extends Coffee {}
class VanillaSugarMilkCoffee extends Coffee {}
```

### Solution
Wrap Objects Instead of Inheriting. Instead of creating many subclasses, you keep a base object, wrap it with decorators that add behaviour.
```
                    Coffee (interface)
                            |
        ------------------------------------------
        |                                        |
 SimpleCoffee (concrete)                 CoffeeDecorator (abstract)
                                                 |
                                     ---------------------------------
                                    |                               |
                            MilkDecorator                  SugarDecorator
                            (wraps coffee)                  (wraps coffee)
                            
Each decorator is a new object that implements the same interface (Coffee), and it wraps another Coffee object (which can be a base coffee or another decorator).
```