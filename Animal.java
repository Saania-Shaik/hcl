// Abstract Parent Class: Cannot do "new Animal()"
abstract class Animal {
    // Concrete method shared by all children
    void sleep() {
        System.out.println("Sleeping...");
    }

    // Abstract method: Children MUST provide their own version
    abstract void makeSound();
}

// Concrete Child Class: Can do "new Dog()"
class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Bark");
    }
}
