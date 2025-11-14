abstract class Shape {

  abstract void area();

  static void show() {
    System.out.println("My Name Is Manthan Singh Tomar");
    System.out.println("shape class is");
  }
}

class Circle extends Shape {
  double r = 5;

  void area() {
    double a = 3.14 * r * r;
    System.out.println("Area of circle is: " + a);
  }
}

class Rectangle extends Shape {
  double l = 6, b = 4;

  void area() {
    double a = l * b;
    System.out.println("Area of rectangle is: " + a);
  }
}

public class Abstract {

  public static void main(String[] args) {
    Shape.show(); 
    Circle c = new Circle();
    c.area();

    Rectangle r = new Rectangle();
    r.area();
  }
}
