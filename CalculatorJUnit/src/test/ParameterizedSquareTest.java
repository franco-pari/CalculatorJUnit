package test;

import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.Collection;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;

import example.Calculator;

@RunWith(Parameterized.class)
public class ParameterizedSquareTest {

    private int param;
    private int result;

    public ParameterizedSquareTest(int param, int result) {
        this.param = param;
        this.result = result;
    }

    @Parameters
    public static Collection<Object[]> squareNumbers() {
        return Arrays.asList(new Object[][] { {2, 4}, {3, 9}, {4, 16} });
    }

    @Test
    public void testSquare() {
        Calculator calc = new Calculator();
        calc.square(param);
        assertEquals(result, calc.getResult());
    }
}