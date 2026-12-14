package org.example;

public class Scientist {

    public static int sumOfDigits(int number) {
        int result = 0;
        while (number > 0) {
            int digit = number % 10;
            result += digit;
            number = number / 10;
        }
        return result;
    }

    public static long powerOfNumber(int n, int k) {
        long result = 1;
        for (int i = 0; i < k; i++) {
            result = result * n;
        }
        return result;
    }

    public static long factorial(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result = result * i;
        }
        return result;
    }

    /**
     * Like {@link #factorial(int)}, but rejects invalid input instead of returning a wrong result.
     *
     * @throws IllegalArgumentException if {@code n} is negative
     * @throws ArithmeticException      if the result does not fit into a {@code long} (n > 20)
     */
    public long strictFactorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers: " + n);
        }
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result = Math.multiplyExact(result, i);
        }
        return result;
    }

    public static boolean hasDigit(int number, int expectedDigit) {
        while (number > 0) {
            if (number % 10 == expectedDigit) {
                return true;
            }
            number = number / 10;
        }
        return false;
    }

    public static double circles(double radius) {
        int counter = 0;
        double result = 0;
        while (radius > 0.5) {
            switch (counter) {
                case 0:
                    // set color RED
                    counter = 1;
                case 1:
                    // set color BLUE
                    counter = 2;
                case 2:
                    // set color GRAY
                    counter = 0;
            }
            result += radius;
            radius = radius * 0.8;
        }
        return result;
    }

}
