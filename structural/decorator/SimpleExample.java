package structural.decorator;

public class SimpleExample {
    public static void main(String[] args) {
        Coffee coffee = new SimpleCoffee();
        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);
        
        System.out.println(coffee.getDescription());
        System.out.println(coffee.cost());
        /*
        SugarDecorator.cost()
        ↓
        MilkDecorator.cost()
        ↓
        SimpleCoffee.cost()
        */
    }
}

// Component interface
interface Coffee {
    String getDescription();
    double cost();
}

// Base object
class SimpleCoffee implements Coffee {
    @Override
    public String getDescription(){
        return "Simple Coffee";
    }

    @Override
    public double cost() {
        return 5.0;
    }
}

// Base decorator
abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

// Concrete Decorators
class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() +", Milk";
    }

    @Override
    public double cost() {
        return coffee.cost() + 2.0;
    }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", Sugar";
    }

    @Override
    public double cost() {
        return coffee.cost() + 1.0;
    }
}
