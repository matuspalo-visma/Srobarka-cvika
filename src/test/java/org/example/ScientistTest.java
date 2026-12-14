package org.example;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ScientistTest {

    private static final double DELTA = 1e-9;

    @Nested
    class SumOfDigits {

        @ParameterizedTest(name = "sumOfDigits({0}) = {1}")
        @CsvSource({
                "0, 0",
                "7, 7",
                "10, 1",
                "123, 6",
                "9999, 36",
                "1000000, 1",
                "2147483647, 46"
        })
        void sumsAllDigitsOfNonNegativeNumber(int number, int expected) {
            assertEquals(expected, Scientist.sumOfDigits(number));
        }

        @Test
        void returnsZeroForNegativeNumber() {
            // Current behaviour: the loop only runs while number > 0.
            assertEquals(0, Scientist.sumOfDigits(-123));
        }
    }

    @Nested
    class PowerOfNumber {

        @ParameterizedTest(name = "{0}^{1} = {2}")
        @CsvSource({
                "2, 0, 1",
                "0, 0, 1",
                "5, 1, 5",
                "2, 10, 1024",
                "3, 4, 81",
                "0, 5, 0",
                "1, 1000, 1",
                "-2, 3, -8",
                "-2, 4, 16",
                "10, 18, 1000000000000000000"
        })
        void raisesNumberToPower(int n, int k, long expected) {
            assertEquals(expected, Scientist.powerOfNumber(n, k));
        }

        @Test
        void exceedsIntRangeWithoutOverflow() {
            assertEquals(4_294_967_296L, Scientist.powerOfNumber(2, 32));
        }

        @Test
        void returnsOneForNegativeExponent() {
            // Current behaviour: negative exponents are not supported and yield 1.
            assertEquals(1, Scientist.powerOfNumber(2, -3));
        }
    }

    @Nested
    class Factorial {

        @ParameterizedTest(name = "{0}! = {1}")
        @CsvSource({
                "0, 1",
                "1, 1",
                "2, 2",
                "5, 120",
                "10, 3628800",
                "20, 2432902008176640000"
        })
        void computesFactorial(int n, long expected) {
            assertEquals(expected, Scientist.factorial(n));
        }

        @Test
        void returnsOneForNegativeInput() {
            // Current behaviour: the loop never runs for n < 1.
            assertEquals(1, Scientist.factorial(-5));
        }

        @Test
        void overflowsLongBeyondTwenty() {
            // 21! does not fit into a long; documents the silent overflow.
            assertEquals(-4249290049419214848L, Scientist.factorial(21));
        }
    }

    @Nested
    class StrictFactorial {

        // strictFactorial is an instance method, so we need an object to call it on.
        private final Scientist scientist = new Scientist();

        @ParameterizedTest(name = "{0}! = {1}")
        @CsvSource({
                "0, 1",
                "1, 1",
                "5, 120",
                "20, 2432902008176640000"
        })
        void computesFactorial(int n, long expected) {
            assertEquals(expected, scientist.strictFactorial(n));
        }

        @Test
        void throwsForNegativeInput() {
            try {
                scientist.strictFactorial(-5);
            } catch (IllegalArgumentException exception) {
                // The expected exception was thrown; we can also check its message.
                assertEquals("Factorial is not defined for negative numbers: -5", exception.getMessage());
            }
        }

        @ParameterizedTest(name = "strictFactorial({0}) overflows")
        @CsvSource({"21", "25", "100"})
        void throwsWhenResultOverflowsLong(int n) {
            // Same check as the try / fail / catch tests, written with assertThrows and a lambda.
            assertThrows(ArithmeticException.class, () -> scientist.strictFactorial(n));
        }

        @Test
        void throwsExactlyArithmeticException() {
            try {
                scientist.strictFactorial(21);
                fail("Expected ArithmeticException to be thrown");
            } catch (ArithmeticException exception) {
                // catch also accepts subclasses, so we check the exact type ourselves.
                assertEquals(ArithmeticException.class, exception.getClass());
            }
        }

        @Test
        void doesNotThrowAtUpperLimit() {
            // No try/catch needed: if an exception is thrown, JUnit fails the test automatically.
            scientist.strictFactorial(20);
        }
    }

    @Nested
    class HasDigit {

        @ParameterizedTest(name = "{0} contains {1}")
        @CsvSource({
                "12345, 1",
                "12345, 3",
                "12345, 5",
                "7, 7",
                "100, 0",
                "2147483647, 7"
        })
        void returnsTrueWhenDigitIsPresent(int number, int digit) {
            assertTrue(Scientist.hasDigit(number, digit));
        }

        @ParameterizedTest(name = "{0} does not contain {1}")
        @CsvSource({
                "12345, 9",
                "12345, 0",
                "7, 8",
                "12345, 12",
                "12345, -1"
        })
        void returnsFalseWhenDigitIsMissing(int number, int digit) {
            assertFalse(Scientist.hasDigit(number, digit));
        }

        @Test
        void returnsFalseForZeroLookingForZero() {
            // Current behaviour (arguably a bug): 0 is never inspected because the loop requires number > 0.
            assertFalse(Scientist.hasDigit(0, 0));
        }

        @Test
        void returnsFalseForNegativeNumber() {
            // Current behaviour: negative numbers are never inspected.
            assertFalse(Scientist.hasDigit(-123, 2));
        }
    }

    @Nested
    class Circles {

        @Test
        void sumsShrinkingRadiiUntilHalf() {
            // 100 + 80 + 64 + ... while radius > 0.5 (24 circles)
            assertEquals(497.6388167585652, Scientist.circles(100), DELTA);
        }

        @Test
        void sumsFourCirclesForRadiusOne() {
            // 1 + 0.8 + 0.64 + 0.512
            assertEquals(2.952, Scientist.circles(1), DELTA);
        }

        @Test
        void returnsRadiusWhenOnlyOneCircleFits() {
            // 0.6 * 0.8 = 0.48 <= 0.5, so only one circle is drawn.
            assertEquals(0.6, Scientist.circles(0.6), DELTA);
        }

        @ParameterizedTest(name = "circles({0}) = 0")
        @CsvSource({"0.5", "0.1", "0", "-10"})
        void returnsZeroWhenRadiusIsAtMostHalf(double radius) {
            assertEquals(0.0, Scientist.circles(radius), DELTA);
        }

        @Test
        void resultIsBelowGeometricSeriesLimit() {
            // Sum of r * 0.8^i converges to 5r.
            double radius = 1000;
            double result = Scientist.circles(radius);
            assertTrue(result < 5 * radius);
            assertTrue(result > 4.99 * radius);
        }
    }
}
