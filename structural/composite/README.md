# Composite Pattern

Core idea: Composite lets you build a tree structure where both single objects and groups of objects share the same interface. So you can operate on one item or operate on a group of items using the same method.

Analogy:  A file is a single object, a folder contains files and other folders, but you can interact with both similarly: open, delete, get size.


### The Problem
- Without composite, you need different logic for single object or collection of objects. For example:
```java
if (item is File) {
    // do file logic
} else if (item is Folder) {
    // loop through children
}
```

Solution: Composite makes both feaf (single object) and composite (group of objects) implement the same interface. 

Composite = “Objects inside objects, all treated the same”