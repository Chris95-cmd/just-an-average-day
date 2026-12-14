package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArrayFunctionsTest {
    ArrayFunctions target = new ArrayFunctions();

    int[] mixed = {3, -7, 10, 0, 4};
    int[] negatives = {-5, -2, -9};
    int[] single = {6};

    @Test void evensOnlyWorks() {
        assertArrayEquals(new int[] {10, 0, 4}, target.evensOnly(mixed));
        assertArrayEquals(new int[] {-2}, target.evensOnly(negatives));
        assertArrayEquals(new int[] {}, target.evensOnly(new int[] {}));
    }

    @Test void oddsOnlyWorks() {
        assertArrayEquals(new int[] {3, -7}, target.oddsOnly(mixed));
        assertArrayEquals(new int[] {-5, -9}, target.oddsOnly(negatives));
        assertArrayEquals(new int[] {}, target.oddsOnly(new int[] {}));
    }

    @Test void addFiveWorks() {
        assertArrayEquals(new int[] {8, -2, 15, 5, 9}, target.addFive(mixed));
        assertArrayEquals(new int[] {0, 3, -4}, target.addFive(negatives));
        assertArrayEquals(new int[] {}, target.addFive(new int[] {}));
    }

    @Test void squareNumbersWorks() {
        assertArrayEquals(new int[] {9, 49, 100, 0, 16}, target.squareNumbers(mixed));
        assertArrayEquals(new int[] {25, 4, 81}, target.squareNumbers(negatives));
        assertArrayEquals(new int[] {}, target.squareNumbers(new int[] {}));
    }
}
