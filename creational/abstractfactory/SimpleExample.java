package creational.abstractfactory;

public class SimpleExample {
    private Button button;
    private Checkbox checkbox;

    public SimpleExample(GUIFactory factory) {
        button = factory.createButton();
        checkbox = factory. creatCheckbox();
    }

    public void render() {
        button.paint();
        checkbox.paint();
    }

    public static void main(String[] args) {
        GUIFactory factory = new WindowsFactory();
        SimpleExample app = new SimpleExample(factory);
        app.render();
    }
}

// Abstract products
interface Button {
    void paint();
}

interface Checkbox {
    void paint();
}

// Concrete products (Faimily 1: Windows)
class WindowButton implements Button {
    public void paint() {
        System.out.println("Rendering Windows Button");
    }
}

class WindowsCheckbox implements Checkbox {
    public void paint() {
        System.out.println("Rendering Windows Checkbox");
    }
}

// Concrete products (Family 2: Mac)
class MacButton implements Button {
    public void paint() {
        System.out.println("Rendering Mac Button");
    }
}

class MacCheckbox implements Checkbox {
    public void paint() {
        System.out.println("Rendering Mac Checkbox");
    }
}

// Abstract factory
// It creates a family of products
interface GUIFactory {
    Button createButton();
    Checkbox creatCheckbox();
}

// Concrete factories
class WindowsFactory implements GUIFactory {
    public Button createButton(){
        return new WindowButton();
    }

    public Checkbox creatCheckbox() {
        return new WindowsCheckbox();
    }
}

class MacFactory implements GUIFactory {
    public Button createButton(){
        return new MacButton();
    }
    public Checkbox creatCheckbox() {
        return new MacCheckbox();
    }
}