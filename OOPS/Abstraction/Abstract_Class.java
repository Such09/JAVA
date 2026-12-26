// Abstract class

package OOPS.Abstraction;

abstract class Animal {         // use abstract keyword
    abstract void sound();
}

class Dog extends Animal {      // inherite childran class
    void  sound() {
        IO.println("Dog bracks");
    }
}

class Cat extends Animal {
    void  sound() {
        IO.println("Cat maows");
    }
}

public class Abstract_Class {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();

        d.sound();
        c.sound();
    }
}
