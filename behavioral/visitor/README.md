# Visitor Pattern
Core idea: Visitor = add new behavior to existing object structures without modifying them.

Follows open/close principle, separation of concerns, easy to extend behavior

Hard to add new elemnt types. If you add Triangle, you must modify all visitors.

<br>

### The Problem
Without visitor pattern:
```
class Circle {
    void draw() {}
    void exportXML() {}   // new feature added here
}
class Rectangle {
    void draw() {}
    void exportXML() {}   // duplicated logic
}
```
Modifying many classes for new features, violates Open/Closed Principle, logic scattered everywhere

<br>

### Solution: Move operations into a separate visitor class.
```
                Visitor Interface
                      │
     ┌────────────────┼────────────────┐
     ▼                ▼                ▼
DrawVisitor     ExportVisitor     AreaVisitor


        Element Interface (accept visitor)
                      │
     ┌────────────────┼────────────────┐
     ▼                ▼                ▼
   Circle         Rectangle         Triangle
```
```java
class Circle implements Shape {
    @Override
    public void accept(ShapeVisitor visitor) {
        visitor.visit(this);
    }
}
class ExportVistor implements ShapeVisitor {
    @Override
    public void visit(Circle circle) {
        System.out.println("Exporting circle to XML");
    }
}
```
Instead of `shape.exportXML() inside every class` in every class, we do `visitor.visit(shape)`. So Shapes stay unchanged, new behavior is added externally.

<br>

### Key Idea: Double Dispatch
1. shape.accept(visitor)
2. visotor.visit(shape)