package at.campus02.bsd;

import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;

public class Main {

    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        Double resultAdd = calculator.add(2,4.7);
        Double resultSub = calculator.subtract(3.5,8.0);
        Double resultDiv = calculator.divide(7,3);
        Double resultMul = calculator.multiply(12,3.5);

        System.out.println("Add: " + resultAdd);
        logger.info("info-logger");
        System.out.println("Subtract: " + resultSub);
        System.out.println("Multiply: " + resultMul);

        logger.error("division by zero!");
        try {
            System.out.println("Divide: " + resultDiv);

        } catch (Exception e) {

        }
        System.out.println("Michaela Hofer");

    }
}

