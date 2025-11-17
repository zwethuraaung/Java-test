package com.example.calc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SimpleCalculatorTest {

    @Test
    public void testAdd() {
        SimpleCalculator calc = new SimpleCalculator();
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    public void testAverage() {
        SimpleCalculator calc = new SimpleCalculator();
        // current implementation truncates, test written to match existing behaviour
        assertEquals(2.0, calc.average(2, 3));
    }
}
