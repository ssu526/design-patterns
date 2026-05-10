package behavioral.visitor;

public class SimpleExample {
    public static void main(String[] args) {
        Shape[] shapes = {new Circle(), new Rectangle()};

        ShapeVisitor exShapeVisitor = new ExportVistor();

        for(Shape shape: shapes) {
            shape.accept(exShapeVisitor);
        }
    }
}

// visitor interface
interface ShapeVisitor {
    void visit(Circle circle);
    void visit(Rectangle rectangle);
}

// Concrete visitor
class ExportVistor implements ShapeVisitor {
    @Override
    public void visit(Circle circle) {
        System.out.println("Exporting circle to XML");
    }

    @Override
    public void visit(Rectangle rectangle) {
        System.out.println("Exporting rectangle to XML");
    }
}


// Element interface
interface Shape {
    void accept(ShapeVisitor visitor);
}

// Concrete elements
class Circle implements Shape {
    @Override
    public void accept(ShapeVisitor visitor) {
        visitor.visit(this);
    }

    public void draw() {
        System.out.println("Drawing circle");
    }
}

class Rectangle implements Shape {
    @Override
    public void accept(ShapeVisitor visitor) {
        visitor.visit(this);
    }

    public void draw() {
        System.out.println("Drawing rectangle");
    }
}
