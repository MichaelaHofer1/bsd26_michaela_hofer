package at.campus02.bsd;

import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;

public class Main {

    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        Double resultAdd = calculator.add(2, 0);
        Double resultSub = calculator.subtract(0, -3);
        Double resultDiv = calculator.divide(8, -78);
        Double resultMul = calculator.multiply(14,2);

        System.out.println("Add: " + resultAdd);
        logger.info("info-logger");
        System.out.println("Subtract: " + resultSub);
        System.out.println("Multiply: " + resultMul);
        System.out.println("Divide: " + resultDiv);

        System.out.println("Michaela Hofer");

    }
}

