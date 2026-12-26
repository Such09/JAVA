// Single Level Inheritance

package OOPS.Inheritances;

class Animal{           // Parent class
    public void eat(){
        IO.println("animal is eating");
    };

    public void sleep(){
        IO.println("animal is sleeping");
    }
}

class Dog extends Animal {      // Child class ----> To aqvaire acquire propertice and method of parent class
    public void sound() {
        IO.println("brack");
    }
}

public class SingleLevel {
    public static void main(String[] args) {
        Dog d1 = new Dog();

        d1.eat();
        d1.sleep();
        d1.sound();
    }
}
