
package session10;

public class Person {

    // Instance variables - fiecare obiect are propriile valori
    private String name;
    private int age;
    private double weightKg;

    // Static variable - este comuna tuturor obiectelor
    private static int personCount = 0;

    // Constructor fara parametri
    public Person() {
    }

    // Constructor cu un parametru
    public Person(String name) {
        this(name, 0, 0);
    }

    // Constructor cu trei parametri
    public Person(String name, int age, double weightKg) {
        this.name = name;
        this.age = age;
        this.weightKg = weightKg;

        personCount++;
    }

    // Metoda care calculeaza media varstei si greutatii
    public double calculateAverageAgeAndWeight() {
        return (age + weightKg) / 2;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getWeightKg() {
        return weightKg;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    // Static getter
    public static int getPersonCount() {
        return personCount;
    }

    // Afisarea obiectului sub forma de String
    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", weightKg=" + weightKg +
                '}';
    }
}
