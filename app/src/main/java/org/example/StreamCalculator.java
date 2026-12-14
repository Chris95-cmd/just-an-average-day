package org.example;

import java.util.Arrays;

public class StreamCalculator {
    public int maximumUsingStream(int[] nums) {
        return Arrays.stream(nums).max().getAsInt();
    }

    public int minimumUsingStream(int[] nums) {
        return Arrays.stream(nums).min().getAsInt();
    }

    public int sumUsingStream(int[] nums) {
        return Arrays.stream(nums).sum();
    }

    public int averageUsingStream(int[] nums) {
        return sumUsingStream(nums) / nums.length;
    }
}
