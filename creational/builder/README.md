# Builder Pattern
Core idea: construct complex objects step by step. Instead of passing 10 parameters to a constructor, you build the object step by step.

### Simple Example
```java
User user = new User.Builder("Mario", 20)
                    .email("mario@mushroomkingdom.com")
                    .phone("123456")
                    .build();
```