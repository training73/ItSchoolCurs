
package session10;

public class PersonDemo {

    public static void main(String[] args) {

        // 1. Crearea unui obiect folosind constructorul fara parametri
        Person person1 = new Person();

        // Setam valorile folosind setters
        person1.setName("Marcel");
        person1.setAge(35);
        person1.setWeightKg(86);

        // Citim valorile folosind getters
        System.out.println("Person 1:");
        System.out.println("Name: " + person1.getName());
        System.out.println("Age: " + person1.getAge());
        System.out.println("Weight: " + person1.getWeightKg());

        System.out.println("--------------------");

        // 2. Crearea unui obiect folosind constructorul cu un parametru
        Person person2 = new Person("Marcela");

        person2.setAge(34);
        person2.setWeightKg(85);

        System.out.println("Person 2:");
        System.out.println(person2);

        System.out.println("--------------------");

        // 3. Crearea unui obiect folosind constructorul cu trei parametri
        Person person3 = new Person("Marcelito", 20, 67);

        System.out.println("Person 3:");
        System.out.println(person3);

        System.out.println("--------------------");

        // Modificam greutatea folosind setter
        person3.setWeightKg(70);

        System.out.println("Person 3 after update:");
        System.out.println(person3);

        System.out.println("--------------------");

        // Apelam o metoda care returneaza o valoare
        System.out.println(
                "Average: " + person3.calculateAverageAgeAndWeight()
        );

        System.out.println("--------------------");

        // Accesam variabila statica prin intermediul clasei
        System.out.println("Total persons created: "
                + Person.getPersonCount());
    }
}
