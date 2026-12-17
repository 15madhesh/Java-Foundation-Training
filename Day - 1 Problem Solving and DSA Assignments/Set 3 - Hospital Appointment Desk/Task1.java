package com.hexaware.set3;

public class Task1 {

    static int linearSearch(int[] patients, int id) {
        for (int i = 0; i < patients.length; i++) {
            if (patients[i] == id)
                return i;
        }
        return -1;
    }

    static int binarySearch(int[] patients, int id) {
        int low = 0, high = patients.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (patients[mid] == id)
                return mid;
            else if (patients[mid] < id)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] patients = {101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112,
                113, 114, 115, 116, 117, 118, 119, 120};
        int[] searchIds = {105, 110, 115, 120, 103, 108, 117, 125};

        long start = System.nanoTime();
        System.out.println("LINEAR SEARCH");
        for (int id : searchIds) {
            int result = linearSearch(patients, id);
            System.out.println("Patient " + id + " : " + (result != -1 ?
                    "Found at index " + result : "Not Found"));}
        long linearTime = System.nanoTime() - start;

        start = System.nanoTime();
        System.out.println("\nBINARY SEARCH");
        for (int id : searchIds) {
            int result = binarySearch(patients, id);
            System.out.println("Patient " + id + " : " + (result != -1 ?
                    "Found at index " + result : "Not Found"));}
        long binaryTime = System.nanoTime() - start;

        System.out.println("\nCOMPARISON");
        System.out.println("Linear Search Time: " + linearTime + " ns");
        System.out.println("Binary Search Time: " + binaryTime + " ns");
    }
}

/**
 * Task 1 OUTPUT
 *
 * LINEAR SEARCH
 * Patient 105 : Found at index 4
 * Patient 110 : Found at index 9
 * Patient 115 : Found at index 14
 * Patient 120 : Found at index 19
 * Patient 103 : Found at index 2
 * Patient 108 : Found at index 7
 * Patient 117 : Found at index 16
 * Patient 125 : Not Found
 *
 * BINARY SEARCH
 * Patient 105 : Found at index 4
 * Patient 110 : Found at index 9
 * Patient 115 : Found at index 14
 * Patient 120 : Found at index 19
 * Patient 103 : Found at index 2
 * Patient 108 : Found at index 7
 * Patient 117 : Found at index 16
 * Patient 125 : Not Found
 *
 * COMPARISON
 * Linear Search Time: 14033215 ns
 * Binary Search Time: 720612 ns
 *
 * Both Linear Search and Binary Search successfully found the same 7 patient IDs.
 * Linear Search checks patient IDs one by one, whereas Binary Search repeatedly divides the sorted records into halves.
 * Therefore, Binary Search is generally faster for large, sorted datasets.
 *
 * Time Complexity:
 * Linear Search	O(n)
 * Binary Search	O(log n)
 *
 */