# Flyweight Pattern
Core idea: Reuse shared objects instead of creating thousands of identical ones. Flyweight saves memory by sharing immutable state between many similar objects and moving variable state outside.

### The Problem
With flyweight:
```
new Tree(type="Oak", x=10, y=20)
new Tree(type="Oak", x=30, y=40)
new Tree(type="Oak", x=50, y=60)
```
If you render a forest: 100,000 trees → 100,000 objects (huge memory waste)

### Solution: Share Common Data
- Share the tree type (Oak, Pine) → intrinsic state
- Store only position per tree → extrinsic state
```
                TreeTypeFactory Factory
                           |
            --------------------------------
            |                              |
     TreeType: Oak (shared)        TreeType: Pine (shared)
            |                              |
            |                              |
     --------------------         --------------------
     |                  |         |                  |
 Tree (10,20)     Tree (30,40)  Tree (50,60)   Tree (70,80)

```
```
Tree {
   x, y          → unique per tree
   reference     → TreeType (shared)
}
```
