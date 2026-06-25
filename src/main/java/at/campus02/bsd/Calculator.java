// description: basic calculator class
// Author:      Michaela Hofer
// last-change: 25-06-2026

package at.campus02.bsd;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * calculator class for basic arithmetic and factorial calculations
 *
 * @author Michaela Hofer
 */
public class Calculator {

    private static final Logger logger = LogManager.getLogger(Calculator.class);

    public Calculator(){

    }

    /**
     * This method adds two numbers
     *
     * @param number1 the first number that should be added
     * @param number2 the second number that should be added
     * @return the sum of number1 and number2
     */
    public double add(double number1, double number2){
        logDebug(number1, number2);
        return number1 + number2;
    }

    /**
     * This method subtracts the second number from the first
     *
     * @param number1 the first number
     * @param number2 the second number that should be subtracted from the first
     * @return the result of the subtraction
     */
    public double subtract(double number1, double number2){
        logDebug(number1, number2);
        return number1 - number2;
    }

    /**
     * This method tries to divide one number through a second one
     *
     * if the second Number is a zero, it will log an error and will return 0 instead
     * @param number1 first number
     * @param number2 second number, should not be zero
     * @return the result of the division
     */
    public double divide(double number1, double number2){
        logDebug(number1, number2);

        if(number2 != 0) {
            return number1 / number2;
        } else {
            logger.error("Error - division with 0");
            return 0;
        }
    }

    /**
     * This method multiplies two numbers
     *
     * @param number1 first number
     * @param number2 second number
     * @return result of the multiplication
     */
    public double multiply(double number1, double number2){
        logDebug(number1, number2);
        return number1 * number2;
    }

    /**
     * This Method logs a message with the parameters of the current method in the log file when called
     *
     * @param num1 first parameter of the current method
     * @param num2 second parameter of the current method
     */
    public void logDebug(double num1, double num2){
        logger.debug("Parameter 1: {}, Parameter 2: {}", num1, num2);
    }


    /**
     * Thsi method returns the factorial of a number
     *
     * @param num the number that we want to know the factorial of
     * @return the factorial of the num
     */
    public int factorial(int num){
        int result = 1;

        if(num < 0) {
            num = num * (-1);
        }

        if(num == 0 || num == 1){
            return 1;
        }

        for (int i = 1; i <= num; i++) {
            result = result * i;
        }

        return result;
    }
}