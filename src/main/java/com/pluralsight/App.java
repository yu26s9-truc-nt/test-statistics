package com.pluralsight;

import java.util.Arrays;
import java.util.Scanner;

public class App 
{
    public static float getAverage(float[] numbers) {
        float sum = 0;
        for (float number : numbers) {
            sum += number;
        }
        return sum / numbers.length;
    }

    public static float getHighestScore(float[] numbers) {
        float highestNumber = numbers[0];
        for (float number : numbers) {
            if (number > highestNumber) highestNumber = number;
        }
        return highestNumber;
    }

    public static float getLowestScore(float[] numbers) {
        float lowestNumber = numbers[0];
        for (float number : numbers) {
            if (number < lowestNumber) lowestNumber = number;
        }
        return lowestNumber;
    }

    public static float getMedian(float[] numbers) {
        Arrays.sort(numbers);
        int n = numbers.length;

        return n % 2 != 0 ? numbers[(int) n / 2] : (numbers[(int) n / 2 - 1] + numbers[(int) n / 2]) / 2;

    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float[] numbers = new float[10];
        System.out.println("Input your 10 test scores in one line, separated by spaces: ");
        for (int i = 0; i < 10; i++) {
            numbers[i] = scanner.nextFloat();
        }

        System.out.printf("Average: %.2f\n", getAverage(numbers));
        System.out.printf("Highest Score: %.2f\n", getHighestScore(numbers));
        System.out.printf("Lowest Score: %.2f\n", getLowestScore(numbers));
        System.out.printf("Median: %.2f\n", getMedian(numbers));
        scanner.close();
    }
}
