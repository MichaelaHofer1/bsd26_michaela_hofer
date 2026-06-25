// description: JUnit testing of the basic arithmetic methods in the calculator class
// Author:      Michaela Hofer
// last-change: 25-06-2026

package at.campus02.bsd;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {
    private Calculator calc;

    @BeforeEach
    public void setup() {
        calc = new Calculator();
    }

    //Addition testing
    @DisplayName("Testing add() method with positive Integers")
    @Test
    public void testAdd1() {
        assertEquals(10, calc.add(6, 4));
    }

    @DisplayName("Testing add() method with negative Integers")
    @Test
    public void testAdd2() {
        assertEquals(-10, calc.add(-5, -5));
    }

    @DisplayName("Testing add() method with Doubles")
    @Test
    public void testAdd() {
        assertEquals(1, calc.add(0.3, 0.7));
    }

    //Subtracting testing
    @DisplayName("Testing subtract() method with positive Integers")
    @Test
    public void testSubtract1() {
        assertEquals(10, calc.subtract(15, 5));
    }

    @DisplayName("Testing subtract() method with negative Integers")
    @Test
    public void testSubtract2() {
        assertEquals(1, calc.subtract(-3, -4));
    }

    @DisplayName("Testing subtract() method with Doubles")
    @Test
    public void testSubtract3() {
        assertEquals(1, calc.subtract(1.3, 0.3));
    }

    //Division testing
    @DisplayName("Testing divide() method with positive Integers")
    @Test
    public void testDivide1() {
        assertEquals(2, calc.divide(6, 3));
    }


    @DisplayName("Testing divide() method with negative Integers")
    @Test
    public void testDivide2() {
        assertEquals(2, calc.divide(-6, -3));
    }

    @DisplayName("Testing divide() method division by zero")
    @Test
    public void testDivide3() {
        assertEquals(0, calc.divide(6, 0));
    }

    //Multiplication testing
    @DisplayName("Testing multiply() method with positive integers")
    @Test
    public void multiply1() {
        assertEquals(8, calc.multiply(2, 4));
    }

    @DisplayName("Testing multiply() method with negative integers")
    @Test
    public void multiply2() {
        assertEquals(8, calc.multiply(-2, -4));
    }

    @DisplayName("Testing multiply() method with doubles")
    @Test
    public void multiply3() {
        assertEquals(8.4, calc.multiply(2.1, 4));
    }
}
