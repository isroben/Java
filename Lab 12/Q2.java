
// Shape Interface
interface Shape {
    void draw();
}

// Circle Class
class Circle implements Shape {
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

// Rectangle Class
class Rectangle implements Shape {
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

// Square Class
class Square implements Shape {
    public void draw() {
        System.out.println("Drawing a Square");
    }
}

// ShapeFactory Class
class ShapeFactory {

    public Shape getShape(String shapeType) {

        if (shapeType == null) {
            return null;
        }

        if (shapeType.equalsIgnoreCase("CIRCLE")) {
            return new Circle();
        }
        else if (shapeType.equalsIgnoreCase("RECTANGLE")) {
            return new Rectangle();
        }
        else if (shapeType.equalsIgnoreCase("SQUARE")) {
            return new Square();
        }

        return null;
    }
}

// Main Class
public class Q2 {
    public static void main(String[] args) {

        // Creating ShapeFactory object
        ShapeFactory factory = new ShapeFactory();

        // Creating Circle object
        Shape shape1 = factory.getShape("CIRCLE");
        shape1.draw();

        // Creating Rectangle object
        Shape shape2 = factory.getShape("RECTANGLE");
        shape2.draw();

        // Creating Square object
        Shape shape3 = factory.getShape("SQUARE");
        shape3.draw();
    }
}
