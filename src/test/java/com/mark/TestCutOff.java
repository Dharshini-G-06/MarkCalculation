package com.mark;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TestCutOff {

    Markconverter converter = new Markconverter();

    @Test
    public void testMaths() {
        assertEquals(95.0, converter.maths(95), 0.001);
    }

    @Test
    public void testPhysics() {
        assertEquals(90.0, converter.physics(90), 0.001);
    }

    @Test
    public void testChemistry() {
        assertEquals(85.0, converter.chemistry(85), 0.001);
    }
}