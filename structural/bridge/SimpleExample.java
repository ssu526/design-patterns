package structural.bridge;

public class SimpleExample {
    public static void main(String[] args){
        Shape redCircle = new Circle(new Red());
        redCircle.draw();

        Shape blueSquare = new Square(new Blue());
        blueSquare.draw();
    }
}

// Color
interface Color {
    void applyColor();
}

class Red implements Color {
    public void applyColor() {
        System.out.println("Applying red color");
    }
}

class Blue implements Color {
    public void applyColor(){
        System.out.println("Applying blue color");
    }
}

// Shape - Abstraction
abstract class Shape {
    protected Color color; // the bridge
    
    // Shapde does not know how color works. It just holds the reference.
    public Shape(Color color) {
        this.color = color;
    }

    public abstract void draw();
}


// Shape - Implementation
class Circle extends Shape {
    public Circle(Color color) {
        super(color);
    }

    public void draw() {
        System.out.println("Drawing Circle");
        color.applyColor();
    }
}

class Square extends Shape {
    public Square(Color color){
        super(color);
    }

    public void draw() {
        System.out.println("Drawing Square");
        color.applyColor();
    }
}
