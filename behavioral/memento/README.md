# Memento Pattern
Core idea: undo/rollback mechanism for an object. Lets you capture and restore an object’s previous state without exposing its internal structure.

### Example: Text Editor
```
                 ┌────────────────────────┐
                 │      Originator        │ modifies state
                 │     (TextEditor)       │
                 │────────────────────────│
                 │ - content: String      │
                 │ + write(text)          │
                 │ + save(): Memento      │
                 │ + restore(memento)     │
                 └───────────┬────────────┘
                             │
              creates / uses │
                             ▼
                 ┌────────────────────────┐
                 │        Memento         │ stores snapshot
                 │   (EditorMemento)      │
                 │────────────────────────│
                 │ - content snapshot     │
                 │ + getContent()         │
                 └───────────▲────────────┘
                             │
              stored in      │
                             │
                 ┌───────────┴────────────┐
                 │       Caretaker        │ keeps stack of snapshots
                 │       (History)        │ 
                 │────────────────────────│
                 │ - stack of mementos    │
                 │ + save(memento)        │
                 │ + undo()               │ pop to restore previous snapshot
                 └────────────────────────┘
```