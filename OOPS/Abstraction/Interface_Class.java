// Interface class 

package OOPS.Abstraction;

interface Vahical {     // use interface keyword
    void start();
    void stop();
}

class Car implements Vahical {      // use implements keyword to acquire method 
    // @Override
    public void start() {
        IO.println("car is start");
    }

    // @Override
    public void stop() {
        IO.println("car is stop");
    }
}

public class Interface_Class {
    public static void main(String[] args) {
        Car c = new Car();

        c.start();
        c.stop();
    }
}
