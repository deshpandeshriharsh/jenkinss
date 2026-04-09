package com.bnmit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class CalculatorTest {
    Calculator Calc = new Calculator();

    @Test
    void add() {
        assertEquals(3,Calc.add(2,1));
    }
    @Test
    void sub() {
        assertEquals(1,Calc.sub(2,1));
    }
}
