class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " is eating.");
    }

    void sleep() {
        System.out.println(name + " is sleeping.");
    }
}


class Dog extends Animal {

    Dog(String name) {
        super(name); 
    }

    void bark() {
        System.out.println(name + " is barking!");
    }
}

// Main class
public class Animal {
    public static void main(String[] args) {
        Dog dog = new Dog("Buddy");

        dog.eat();    // inherited from Animal
        dog.sleep();  // inherited from Animal
        dog.bark();   // Dog's own method
    }
}
