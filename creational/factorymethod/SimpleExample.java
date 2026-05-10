package creational.factorymethod;

public class SimpleExample {
    public static void main(String[] args) {
        AnimalCreator dogCreator= new DogCreator();
        dogCreator.makeSound();

        AnimalCreator catCreator = new CatCreator();
        catCreator.makeSound();
    }
}


// Product interface
interface Animal {
    void speak();
}

// Concrete products
class Dog implements Animal {
    public void speak() {
        System.out.println("Woof!");
    }
}

class Cat implements Animal {
    public void speak() {
        System.out.println("Meow");
    }
}

// Creator (abstract class)
abstract class AnimalCreator {
        // Factory method
        public abstract Animal createAnimal();
        
        public void makeSound() {
            Animal animal = createAnimal();
            animal.speak();
        }
}

// Concrete creators
class DogCreator extends AnimalCreator {
    public Animal createAnimal() {
        return new Dog();
    }
}

class CatCreator extends AnimalCreator {
    public Animal createAnimal() {
        return new Cat();
    }
}