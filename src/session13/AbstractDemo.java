package session13;

interface Scratching{
    public static final int nrOfTails = 1;
    void isScratching();
}

abstract class Animal{
    public String name;
    public Animal(String name) {
        this.name = name;
    }
    public void eat(){
        System.out.println("My animal is eating");
    }
    public final void sleep(){
        System.out.println("My animal is sleeping");
    }
    public abstract void makeSound();
}

class Dog extends Animal{

    public Dog(String name){
        super(name);
    }

    @Override
    public void makeSound(){
        System.out.println("My dog barks");
    }
}

class Cat extends Animal implements Scratching{
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("My cat meaws");
    }

    @Override
    public void isScratching() {
        System.out.println("My cat is scratching");
    }
}

public class AbstractDemo {
    static void main() {
//        Animal animal = new Animal("Animal"); nu pot sa creez obiect din clasa abstracta

        Dog dog = new Dog("Patrocle");
        dog.makeSound();
        dog.eat();
        dog.sleep();

        Animal cat = new Cat("Scout");
        cat.makeSound();
        cat.sleep();
        cat.eat();

        Cat cat2 = new Cat("Oreo");
        cat2.isScratching();
    }
}
