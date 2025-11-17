package com.example.str;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringUtilsTest {

    @Test
    public void testRepeat() {
        StringUtils utils = new StringUtils();
        assertEquals("HiHiHi", utils.repeatText("Hi", 3));
    }
}
