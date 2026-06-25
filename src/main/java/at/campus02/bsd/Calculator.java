// description: basic calculator class
// Author:      Michaela Hofer
// last-change:  17-06-2026

package at.campus02.bsd;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Calculator {

    private static final Logger logger = LogManager.getLogger(Calculator.class);

    public Calculator(){

    }

    public double add(double number1, double number2){
        logDebug(number1, number2);
        return number1 + number2;
    }

    public double subtract(double number1, double number2){
        logDebug(number1, number2);
        return number1 - number2;
    }

    public double divide(double number1, double number2){
        logDebug(number1, number2);

        if(number2 != 0) {
            return number1 / number2;
        } else {
            logger.error("Error - division with 0");
            return 0;
        }
    }

    public double multiply(double number1, double number2){
        logDebug(number1, number2);
        return number1 * number2;
    }

    public void logDebug(double num1, double num2){
        logger.debug("Parameter 1: {}, Parameter 2: {}", num1, num2);
    }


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