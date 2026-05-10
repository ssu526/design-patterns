# Bridge Pattern
Core idea: Bridge is used when you have two independent dimensions that can change, and you don’t want to create a new class for every combination.

### The Problem
Imagine you’re building a shape drawing system.
You have Circle and Square. You can draw with Red or Blue color.
If you use inheritance, you might create RedCircle, BlueCircle, RedSquare, BlueSquare. Now imaging adding Green, Triangle, your classes explode.

### The Trick
Instead of combining shape + color into one class, you separate them, then connect them using composition. That connection is the "bridge".

Bridge = Split one big inheritance tree into two smaller trees connected by a reference.


## Example
```
                Shape                            Color
                  |                                |
        -------------------                 -------------------
        |                 |                 |                 |
      Circle            Square             Red              Blue
```
```
        Abstraction Side                 Implementation Side
       -------------------              ----------------------
       
              Shape  ------- HAS A -------->  Color
                |                               |
        -------------------              -------------------
        |                 |              |                 |
      Circle            Square          Red              Blue
```
```java
new Circle(new Red())
new Square(new Blue())
```
```
Shape hierarchy   +   Color hierarchy
      |                        |
      -- linked via reference --

Think "Shape  ---- uses ---->  Color", not "RedCircle extends Circle".
```
