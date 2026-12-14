package com.example.maven3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void testAdd() {
        App app = new App();
        assertEquals(8, app.add(5, 3), "5 + 3 should equal 8");
    }

    @Test
    public void testMultiply() {
        App app = new App();
        assertEquals(15, app.multiply(5, 3), "5 * 3 should equal 15");
    }
}
