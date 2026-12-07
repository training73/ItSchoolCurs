package session11;

public class AnimalDemo {

    static void main(String[] args) {
        Animal animal = new Animal("Animal");
        System.out.println(animal.getName());
        animal.makeSound();

        Cat pisica = new Cat("Garfield", 9);
        pisica.makeSound();
        System.out.println( pisica.getName() );
        pisica.setName("Scout");
        System.out.println(pisica.getName());

        Dog caine = new Dog("Rex", "BullTerier");
        caine.makeSound();
    }
}
