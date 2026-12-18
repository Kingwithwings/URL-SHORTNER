package com.url.shortner.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ShortCodeGeneratorTest {
    
    String code = ShortCodeGenerator.generate();

    @Test
    public void testCodeLength() {
        assertEquals(6, code.length());
    }

    @Test
    public void testCodeIsNotNull() {
        assertNotNull(code);
    }

    @Test
    public void testCodeFormat() {
       assertTrue(code.matches("[a-zA-Z0-9]{6}"));
    }
}
