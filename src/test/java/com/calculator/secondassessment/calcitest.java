package com.calculator.secondassessment;

import org.junit.Test;
import static org.junit.Assert.*;

public class calcitest {

    calci calculator = new calci();

    @Test
    public void testAddition() {
        assertEquals(10, calculator.add(5, 5));
    }

    @Test
    public void testSubtraction() {
        assertEquals(5, calculator.subtract(10, 5));
    }

    @Test
    public void testMultiplication() {
        assertEquals(20, calculator.multiply(4, 5));
    }

    @Test
    public void testDivision() {
        assertEquals(5, calculator.divide(25, 5));
    }
}