package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoopCalculatorTest {
    LoopCalculator target = new LoopCalculator();

    int[] mixed = {3, -7, 10, 0, 4};
    int[] negatives = {-5, -2, -9};
    int[] single = {6};

    @Test void maximumUsingForLoopWorks() {
        assertEquals(10, target.maximumUsingForLoop(mixed));
        assertEquals(-2, target.maximumUsingForLoop(negatives));
        assertEquals(6, target.maximumUsingForLoop(single));
    }

    @Test void minimumUsingForLoopWorks() {
        assertEquals(-7, target.minimumUsingForLoop(mixed));
        assertEquals(-9, target.minimumUsingForLoop(negatives));
        assertEquals(6, target.minimumUsingForLoop(single));
    }

    @Test void sumUsingForLoopWorks() {
        assertEquals(10, target.sumUsingForLoop(mixed));
        assertEquals(-16, target.sumUsingForLoop(negatives));
        assertEquals(6, target.sumUsingForLoop(single));
    }

    @Test void averageUsingForLoopWorks() {
        assertEquals(2, target.averageUsingForLoop(mixed));
        assertEquals(-5, target.averageUsingForLoop(negatives));
        assertEquals(6, target.averageUsingForLoop(single));
    }
}
