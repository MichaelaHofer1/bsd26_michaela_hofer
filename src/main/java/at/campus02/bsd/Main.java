// Description: Main class, calls the calculator methods
// Author:      Michaela Hofer
// last-change: 25-06-2026

package at.campus02.bsd;

/**
 * The main class which calls the methods of the calculator and prints them to the console
 *
 * @author Michaela Hofer
 */
public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        Double resultAdd = calculator.add(2,3.5);
        Double resultSub = calculator.subtract(3.5,1.0);
        Double resultDiv = calculator.divide(7,2);
        Double resultMul = calculator.multiply(2,5.5);

        System.out.println("Add: " + resultAdd);
        System.out.println("Substract: " + resultSub);
        System.out.println("Divide: " + resultDiv);
        System.out.println("Multiply: " + resultMul);
        System.out.println("Michaela Hofer");
    }
}

