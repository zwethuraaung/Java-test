package com.example.loop;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class LooperTest {
    @Test
    public void testLoopRuns() {
        Looper looper = new Looper();
        assertDoesNotThrow(() -> looper.printNumbers());
    }
}
