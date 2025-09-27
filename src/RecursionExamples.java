public class RecursionExamples {

    // Task 1: Print "Hello World" n times recursively
    static void printHello(int n) {
        if (n == 0) return;
        System.out.println("Hello World");
        printHello(n - 1);
    }

    // Task 2: Sum of numbers between n1 and n2 that are multiples of 7
    static int sumMultiplesOf7(int n1, int n2) {
        if (n1 > n2) return 0;
        if (n1 % 7 == 0) {
            return n1 + sumMultiplesOf7(n1 + 1, n2);
        } else {
            return sumMultiplesOf7(n1 + 1, n2);
        }
    }

    // Task 3: Recursive Binary Search
    static int binarySearch(int[] arr, int left, int right, int target) {
        if (left > right) return -1;

        int mid = left + (right - left) / 2;

        if (arr[mid] == target) return mid;
        else if (arr[mid] > target)
            return binarySearch(arr, left, mid - 1, target);
        else
            return binarySearch(arr, mid + 1, right, target);
    }

    // Main method (program starts here)
    public static void main(String[] args) {
        // Task 1
        printHello(3);

        // Task 2
        System.out.println("Sum of multiples of 7: " + sumMultiplesOf7(1, 20));

        // Task 3
        int[] arr = {1, 3, 5, 7, 9, 11};
        int index = binarySearch(arr, 0, arr.length - 1, 7);
        System.out.println("Index of 7: " + index);
    }
}
