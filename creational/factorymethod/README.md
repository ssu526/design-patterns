# Factory Method Pattern

Core idea: The parent class defines the process, the subclass defines the actual object creation.

### Structure
1. Product (interface)
2. Concrete Products
3. Creator (abstract class)
4. Concrete Creators


### Simple Example
```
Product
                      <<interface>>
                          Animal
                            ▲
                            │
                ┌───────────┴───────────┐
                │                       │
            Dog                     Cat
        (ConcreteProduct)       (ConcreteProduct)



Creator
                        <<abstract>>
                        AnimalCreator
    ------------------------------------------------------
    + createAnimal() : Animal   ← Factory Method, abstract
    + makeSound()               ← Uses createAnimal() to create a concrete product
    ------------------------------------------------------
                            ▲
                            │
        ┌───────────────────┴────────────────┐
        │                                    │
   DogCreator                           CatCreator
(ConcreteCreator)                       (ConcreteCreator)
implements createAnimal()               implements createAnimal()
→ return Dog                            → return Cat
```


### Factory Object vs Factory Method
Factory object
```java
class AnimalFactory {
    public static Animal create(String type) {
        if (type.equals("dog")) return new Dog();
        if (type.equals("cat")) return new Cat();
        throw new IllegalArgumentException();
    }
}
```
```
Client
   │
   ▼
AnimalFactory  ← contains if/else
   │
   ├── new Dog()
   ├── new Cat()
   └── new Bird()
```
Factory method
```java
abstract class AnimalCreator {
        // Factory method
        public abstract Animal createAnimal();
        
        public void makeSound() {
            Animal animal = createAnimal();
            animal.speak();
        }
}
```
```
Client
   │
   ▼
AnimalCreator (abstract)
   │
   ├── DogCreator → new Dog()
   ├── CatCreator → new Cat()
   └── BirdCreator → new Bird()
```