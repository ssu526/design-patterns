# Factory Pattern

Core Idea: 
Create objects without exposing the creation logic to the client.
All factory patterns encapsulate the instantiations of concrete types. 

<br>

## Factory Object
- “Give me a string, I’ll give you an object”
- Centralized creation logic, use if/switch, usually static method, easy to implement
- Violates open/closed principle
```java
class ShapeFactory {
    public static Shape createShape(String type) {
        if (type.equals("circle")) return new Circle();
        if (type.equals("square")) return new Square();
        throw new IllegalArgumentException("Unknown shape");
    }
}
```

<br>

## Factory Method
- “Subclasses decide what I create”
- Instead of one big factory, you define a method that subclasses override. Creation is delegated to subclasses.
- Structure
    - Creator(abstract class/interface)
    - Concrete creators
    - Product interface
    - Product implementations
- Follows open/close principle, removes if/else creation logic, supports polymorphic creation.

<br>

## Abstract Factory
- “Give me a factory, I’ll give you a whole compatible ecosystem of objects”
- Instead of one product, you create multiple related products together.
- Structure
    - AbstractFactory (interface)
    - ConcreteFactory (WindowsFactory, MacFactory)
    - Abstract Products (Button, Checkbox)
    - Concrete Products (Windows/Mac versions)