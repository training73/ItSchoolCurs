package session11;

public class Animal {

    public String name;

    public Animal(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public void makeSound(){
        System.out.println("Animal makes a sound");
    }
}

class Cat extends Animal{

    public int lives;

    public Cat(String name, int lives){
        super(name);
        this.lives = lives;
    }

    @Override
    public void makeSound(){
        System.out.println("My cat meaws");
    }

    public void killCat(){
        lives--;
        if(lives == 0){
            System.out.println("My cat is in a better place");
        }
    }

}

class Dog extends Animal{

    public String breed;


    public Dog(String name, String breed){
        super(name);
        this.breed = breed;
    }

    @Override
    public void makeSound(){
        System.out.println("My dog Barks");
    }
}