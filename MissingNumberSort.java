// public class MissingNumber {

//     public static int findMissing(int[] a) {
//         int n = a.length;

//         // Step 1: Replace negative numbers and zeros with a dummy value (n + 1)
//         for (int i = 0; i < n; i++) {
//             if (a[i] <= 0 || a[i] > n) {
//                 a[i] = n + 1; // Mark invalid numbers
//             }
//         }

//         // Step 2: Mark existing numbers in range 1 to n by modifying indices
//         for (int i = 0; i < n; i++) {
//             int val = Math.abs(a[i]); // Get absolute value to avoid interference
//             if (val >= 1 && val <= n) {
//                 a[val - 1] = -Math.abs(a[val - 1]); // Mark index (make negative)
//             }
//         }

//         // Step 3: Find the first positive index, which represents the missing number
//         for (int i = 0; i < n; i++) {
//             if (a[i] > 0) { // First unmarked index
//                 return i + 1;
//             }
//         }

//         // If all numbers from 1 to n are present, return n + 1
//         return n + 1;
//     }

//     public static void main(String[] args) {
//         int[] a = {2, -1, 1};
//         System.out.println("The missing number is: " + findMissing(a));
//     }
// }
import java.util.Arrays;

public class MissingNumberSort {

    public static int findMissing(int[] a) {
        Arrays.sort(a); // Step 1: Sort the array

        int expected = 1; // We start looking for 1

        for (int i = 0; i < a.length; i++) {
            if (a[i] <= 0) continue; // Ignore negative numbers and zero

            if (a[i] == expected) {
                expected++; // Move to next expected number
            } else if (a[i] > expected) {
                return expected; // Missing number found
            }
        }

        // If no number is missing in range, return next expected number
        return expected;
    }

    public static void main(String[] args) {
        int[] a = {3, 4, -1, 1};
        System.out.println("The missing number is: " + findMissing(a));
    }
}
