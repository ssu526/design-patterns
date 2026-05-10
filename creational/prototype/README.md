# Prototype Pattern

### Core idea:
- Create a new object by copying an existing object (a prototype) instead of building it from scratch.
- So instead of `new user("Mario", 20, "Mushroom Kingdom")`, you do `User copy = originalUser.clone()`

### Structure
1. A `clone()` method
2. A prototype object
3. Copying instead of creating

