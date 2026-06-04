package practice;

public class NewExample {

    private static long[] fibonacciCache;

    public static void main(String[] args) {

        int num = 15;
        fibonacciCache = new long[num + 1];

        for (int i = 0; i <= num; i++) {
            System.out.println(fibonacci(i));
        }
    }

    private static long fibonacci(int num) {
        if (num <= 1)
            return num;
        if (fibonacciCache[num] != 0)
            return fibonacciCache[num];
        long nthFibonacciNumber = fibonacci(num - 1) + fibonacci(num - 2);
        fibonacciCache[num] = nthFibonacciNumber;
        return nthFibonacciNumber;
    }
}
