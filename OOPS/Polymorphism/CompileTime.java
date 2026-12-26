// Compile Time Polymorphism

package OOPS.Polymorphism;

class Calculate {
    public void sum() {
        IO.println("Performe sum operation");
    }

    public void sum(int a, int b) {
        IO.println("Sum is: " + (a + b));
    }

    public void sum(int a, int b, int c) {
        IO.println("Sum is: " + (a + b + c));
    }
}
public class CompileTime {
    public static void main(String[] args) {
        Calculate c = new Calculate();

        c.sum();
        c.sum(10, 20);
        c.sum(10, 20, 30);

    }
}
