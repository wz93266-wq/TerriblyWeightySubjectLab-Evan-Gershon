package com.reset;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class AppTest {

    Converter converter;
    @BeforeEach
    void setUp() {
        converter = new Converter();
    }

    @Test
    public void testZeroOuncesToPounds() {
        assertEquals("0.0000 lbs",converter.OuncesToPounds(0));
    }

    @Test
    public void testOneOunceToPounds() {
        assertEquals("0.0625 lbs", converter.OuncesToPounds(1));
    }

    @Test
    public void testTwoOuncesToPounds() {
        assertEquals("0.125 lbs",converter.OuncesToPounds(2));
    }

    @Test
    public void testSixteenOuncesToPounds() {
        assertEquals("1.0 lbs",converter.OuncesToPounds(16));
    }

    @Test
    public void testTwentyFourOuncesToPounds() {
        assertEquals("1.5 lbs",converter.OuncesToPounds(24));
    }

    @Test
    public void testThirtyTwoOuncesToPounds() {
        assertEquals("2.0 lbs",converter.OuncesToPounds(32));
    }

    @Test
    public void testZeroOuncesToPoundsAndOunces() {
        assertEquals("0 lbs 0 oz",converter.OuncesToPoundsAndOunces(0));
    }

    @Test
    public void testOneOunceToPoundsAndOunces() {
        assertEquals("0 lbs 1 oz",converter.OuncesToPoundsAndOunces(1));
    }

    @Test
    public void testTwoOuncesToPoundsAndOunces() {
        assertEquals("0 lbs 2 oz",converter.OuncesToPoundsAndOunces(2));
    }

    @Test
    public void test16OuncesToPoundsAndOunces() {
        assertEquals("1 lbs 0 oz",converter.OuncesToPoundsAndOunces(16));
    }

    @Test
    public void test24OuncesToPoundsAndOunces() {
        assertEquals("1 lbs 8 oz",converter.OuncesToPoundsAndOunces(24));
    }

    @Test
    public void test32OuncesToPoundsAndOunces() {
        assertEquals("2 lbs 0 oz",converter.OuncesToPoundsAndOunces(32));
    }
}
