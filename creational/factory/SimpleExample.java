package creational.factory;

public class SimpleExample {
    public static void main(String[] args) {
        Animal dog = AnimalFactory.createAnimal(AnimalType.DOG);
        dog.speak();
        
        Animal cat = AnimalFactory.createAnimal(AnimalType.CAT);
        cat.speak();
    }
}

// Interface
interface Animal {
    void speak();
}

// Concrete implementation
class Dog implements Animal {
    public void speak() {
        System.out.println("Woof!");
    }
}

class Cat implements Animal {
    public void speak() {
        System.out.println("Meow!");
    }
}

enum AnimalType {
    DOG, CAT
}

// Factory
class AnimalFactory {
    private AnimalFactory(){}
    public static Animal createAnimal(AnimalType type){
        switch (type) {
            case DOG: return new Dog();
            case CAT: return new Cat();
            default: throw new IllegalArgumentException("Unknown type");
        }
    }
}