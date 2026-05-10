# Iterator Pattern
Core idea: Iterator = a way to access elements one by one without knowing how they’re stored.

### The Problem
Without Iterator pattern:
```java
List<String> list = new ArrayList<>();

for (int i = 0; i < list.size(); i++) {
    System.out.println(list.get(i));
}
```
This exposes indexing logic and internal structure. If tomorrow it becomes a tree or linked list, your traversal code changes.

### Solution: Encapsulate traversal logic in a separate object.
```
┌──────────────────────────────┐        ┌──────────────────────────────┐
│        <<interface>>         │        │        <<interface>>         │
│         Iterator<T>          │        │        Collection<T>         │
│──────────────────────────────│        │──────────────────────────────│
│ + hasNext(): boolean         │        │ + createIterator():          │
│ + next(): T                  │        │     Iterator<T>              │
└───────────────▲──────────────┘        └───────────────▲──────────────┘
                │ implements                            │ implements
                │                                       │
┌───────────────┴──────────────┐        ┌───────────────┴──────────────┐
│       ConcreteIterator       │        │     ConcreteCollection       │
│──────────────────────────────│        │──────────────────────────────│
│ - index: int                 │        │ - items: List<T>             │
│ - collection: Collection<T>  │        │ + createIterator():          │
│ + hasNext(): boolean         │        │     Iterator<T>              │
│ + next(): T                  │        │                              │
└──────────────────────────────┘        └──────────────────────────────┘
 

Client ──► Collection<T> ──► createIterator() ──► Iterator<T>
 ```