// RecursionPractice.java
public class RecursionPractice {

    /**
     * factorial(int n)
     * Returns n! (n factorial) using recursion.
     *
     * Base case:
     * - When n == 0, return 1 (because 0! = 1).
     *
     * Recursive case:
     * - Return n * factorial(n - 1).
     *
     * Moves toward base case:
     * - Each call reduces n by 1, eventually reaching 0.
     */
    public static int factorial(int n) {
        // Base case: stop when n reaches 0
        if (n == 0) {
            return 1;
        }

        // Recursive case: multiply n by factorial of (n - 1)
        return n * factorial(n - 1);
    }

    /**
     * sumArray(int[] arr, int index)
     * Returns the sum of all elements in arr starting from index.
     *
     * Base case:
     * - When index == arr.length, we've gone past the last element, so return 0.
     *
     * Recursive case:
     * - Return arr[index] + sumArray(arr, index + 1).
     *
     * Moves toward base case:
     * - Each call increases index by 1, eventually reaching arr.length.
     */
    public static int sumArray(int[] arr, int index) {
        // Base case: when index reaches the end, no more elements to add
        if (index == arr.length) {
            return 0;
        }

        // Recursive case: add current element and recurse to the next index
        return arr[index] + sumArray(arr, index + 1);
    }

    /**
     * fibonacci(int n)
     * Returns the nth Fibonacci number using recursion.
     * Fibonacci sequence: 0, 1, 1, 2, 3, 5, 8, 13, ...
     *
     * Base cases:
     * - If n == 0, return 0.
     * - If n == 1, return 1.
     *
     * Recursive case:
     * - Return fibonacci(n - 1) + fibonacci(n - 2).
     *
     * Moves toward base case:
     * - Each call reduces n closer to 1 or 0.
     */
    public static int fibonacci(int n) {
        // Base cases: first two Fibonacci numbers
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }

        // Recursive case: sum of the previous two Fibonacci numbers
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        // Test factorial
        int factResult = factorial(5);
        System.out.println("factorial(5) = " + factResult); // Expected: 120

        // Test sumArray
        int[] nums = {2, 4, 6, 8};
        int sumResult = sumArray(nums, 0);
        System.out.println("sumArray({2,4,6,8}, 0) = " + sumResult); // Expected: 20

        // Test fibonacci
        int fibResult = fibonacci(7);
        System.out.println("fibonacci(7) = " + fibResult); // Expected: 13
    }
}
