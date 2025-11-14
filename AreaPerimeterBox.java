class Rectangle {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    void area() {
        double area = length * breadth;
        System.out.println("My Name Is Manthan Singh Tomar");
        System.out.println("Area of Rectangle: " + area);
    }

    void perimeter() {
        double perimeter = 2 * (length + breadth);
        System.out.println("Perimeter of Rectangle: " + perimeter);
    }
}

class Box extends Rectangle {
    double height;

    Box(double length, double breadth, double height) {
        super(length, breadth);   
        this.height = height;
    }

    void volume() {
        double volume = length * breadth * height;
        System.out.println("Volume of Box: " + volume);
    }
}

public class AreaPerimeterBox {
    public static void main(String[] mst) {
        Box b = new Box(5, 3, 4);

        b.area();        
        b.perimeter();   
        b.volume();      
    }
}
