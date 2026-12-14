package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StreamCalculatorTest {
    StreamCalculator target = new StreamCalculator();

    int[] mixed = {3, -7, 10, 0, 4};
    int[] negatives = {-5, -2, -9};
    int[] single = {6};

    @Test void maximumUsingStreamWorks() {
        assertEquals(10, target.maximumUsingStream(mixed));
        assertEquals(-2, target.maximumUsingStream(negatives));
        assertEquals(6, target.maximumUsingStream(single));
    }

    @Test void minimumUsingStreamWorks() {
        assertEquals(-7, target.minimumUsingStream(mixed));
        assertEquals(-9, target.minimumUsingStream(negatives));
        assertEquals(6, target.minimumUsingStream(single));
    }

    @Test void sumUsingStreamWorks() {
        assertEquals(10, target.sumUsingStream(mixed));
        assertEquals(-16, target.sumUsingStream(negatives));
        assertEquals(6, target.sumUsingStream(single));
    }

    @Test void averageUsingStreamWorks() {
        assertEquals(2, target.averageUsingStream(mixed));
        assertEquals(-5, target.averageUsingStream(negatives));
        assertEquals(6, target.averageUsingStream(single));
    }
}

