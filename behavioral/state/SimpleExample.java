package behavioral.state;

public class SimpleExample {
    public static void main(String[] args) {
        VendingMachine machine = new VendingMachine();

        State ready = new ReadyState(machine);
        machine.setState(ready);

        machine.insertMoney();
        machine.dispense();
    }
}

// State interface
interface State {
    void insertMoney();
    void dispense();
}

// Context (Vending machine)
class VendingMachine {
    private State state;

    public void setState(State state) {
        this.state = state;
    }

    public void insertMoney() {
        state.insertMoney();
    }

    public void dispense() {
        state.dispense();
    }
}

// Concrete states
class ReadyState implements State {
    private VendingMachine machine;

    public ReadyState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Money inserted");
        machine.setState(new HasMoneyState(machine));
    }

    @Override
    public void dispense() {
        System.out.println("Insert money first");
    }
}

class HasMoneyState implements State {
    private VendingMachine machine;

    public HasMoneyState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertMoney() {
        System.out.println("Already has money");
    }

    @Override
    public void dispense() {
        System.out.println("Dispensing item...");
        machine.setState(new ReadyState(machine));
    }
}

class OutOfStockState implements State {
    @Override
    public void insertMoney() {
        System.out.println("Cannot insert money, out of stock");
    }

    @Override
    public void dispense() {
        System.out.println("No items available");
    }
}