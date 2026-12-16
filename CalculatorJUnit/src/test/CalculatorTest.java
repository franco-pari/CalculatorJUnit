package test;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import example.Calculator;

public class CalculatorTest {

    private Calculator calc;

    @Before
    public void setUp() {
        calc = new Calculator();
    }

    @Test
    public void testAdd() {
        calc.add(2);
        assertEquals(2, calc.getResult());
    }

    @Test
    public void testSubtract() {
        calc.subtract(1);
        assertEquals(-1, calc.getResult());
    }
}