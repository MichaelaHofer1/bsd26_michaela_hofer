package at.campus02.bsd;

import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;

public class Main {

    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        Double resultAdd = calculator.add(2, 3.9);
        Double resultSub = calculator.subtract(5, 8.0);
        Double resultDiv = calculator.divide(7.12, 3);
        Double resultMul = calculator.multiply(43, 3.5);

        System.out.println("Add: " + resultAdd);
        logger.info("info-logger");
        System.out.println("Subtract: " + resultSub);
        System.out.println("Multiply: " + resultMul);
        System.out.println("Divide: " + resultDiv);

        System.out.println("Michaela Hofer");
    }
}

