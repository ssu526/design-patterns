# Strategy Pattern
Core idea: Strategy = choose the algorithm you want to use at runtime. Instead of hardcoding logic inside a class, you inject different behaviors (strategies).

### The Problem
Without strategy:
```java
if (type == "car") {
    // driving logic
} else if (type == "bike") {
    // biking logic
} else if (type == "walk") {
    // walking logic
}
```
Messy, hard to extend violates open/closed principle


### Solution: Separate Algorithms
Each behavior becomes its own class.
```
          Strategy Interface
                  |
     ---------------------------
     |            |            |
 FastRoute   WalkRoute   BikeRoute
```