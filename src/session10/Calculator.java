
package session10;

public class Calculator {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        // Metoda fara parametri
        calculator.displayInfo();

        // Metoda cu parametri, fara return
        calculator.printSum(4, 6);

        // Metoda cu parametri si return
        int result = calculator.calculateSum(2, 3);
        System.out.println("Sum: " + result);

        // Metoda fara parametri, cu return
        int defaultResult = calculator.calculateDefaultSum();
        System.out.println("Default sum: " + defaultResult);

        // Metoda cu numar variabil de parametri
        System.out.println(calculator.calculateTotal(1, 2, 3, 4, 5));
        System.out.println(calculator.calculateTotal(10, 20));
        System.out.println(calculator.calculateTotal(1, 4, 10));
    }

    public void displayInfo() {
        System.out.println("Calculator is ready!");
    }

    public void printSum(int firstNumber, int secondNumber) {
        int result = firstNumber + secondNumber;
        System.out.println("Sum: " + result);
    }

    public int calculateSum(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
    }

    public int calculateDefaultSum() {
        int firstNumber = 10;
        int secondNumber = 15;

        return firstNumber + secondNumber;
    }

    public int calculateTotal(int... numbers) {
        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }
}
