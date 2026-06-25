package at.campus02.bsd;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * JUnit testing of the factorial method in the calculator class
 *
 * @author Michaela Hofer
 */
public class FactorialTest {
    private Calculator calc;

    @BeforeEach
    public void setup() {
        calc = new Calculator();
    }

    @DisplayName("testing of the factorial method")
    @Test
    public void factorialTest1(){
        assertEquals(1, calc.factorial(0));
    }

    @DisplayName("testing of the factorial method")
    @Test
    public void factorialTest2(){
        assertEquals(1, calc.factorial(1));
    }

    @DisplayName("testing of the factorial method")
    @Test
    public void factorialTest3(){
        assertEquals(6, calc.factorial(3));
    }

    @DisplayName("testing of the factorial method")
    @Test
    public void factorialTest4(){
        assertEquals(6, calc.factorial(-3));
    }
}
