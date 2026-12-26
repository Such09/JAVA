// Hierarchical Inheritances
// One Parent & Multipale Childran

package OOPS.Inheritances;

class Shape {
    public void area() {
        IO.println("Total area");
    };
}

class Tringle extends Shape {
    
}

class Circle extends Shape {

}

public class Hierarchical {
    public static void main(String[] args) {
        Tringle t = new Tringle();
        Circle c = new Circle();

        t.area();
        c.area();
    }
}
