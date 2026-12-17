package com.hexaware.set2;

public class Task5 {

    public static void bruteforce(Transaction[] arr) {
        int min = arr[0].amt;
        int max = arr[0].amt;
        int comp = 0;
        for (int i = 1; i < arr.length; i++) {
            comp++;
            if (arr[i].amt < min) {
                min = arr[i].amt;
            }
            comp++;
            if (arr[i].amt > max) {
                max = arr[i].amt;
            }
        }

        System.out.println("Brute Force Result");
        System.out.println("Minimum Amount : " + min);
        System.out.println("Maximum Amount : " + max);
        System.out.println("Comparisons     : " + comp);
    }

    public static int[] divide(Transaction[] arr, int low, int high, int[] comp) {

        int[] result = new int[2];
        if (low == high) {
            result[0] = arr[low].amt;
            result[1] = arr[low].amt;
            return result;
        }

        if (high == low + 1) {
            comp[0]++;
            if (arr[low].amt < arr[high].amt) {
                result[0] = arr[low].amt;
                result[1] = arr[high].amt;
            } else {
                result[0] = arr[high].amt;
                result[1] = arr[low].amt;
            }
            return result;
        }
        int mid = (low + high) / 2;

        int[] left = divide(arr, low, mid, comp);
        int[] right = divide(arr, mid + 1, high, comp);

        comp[0]++;
        result[0] = Math.min(left[0], right[0]);

        comp[0]++;
        result[1] = Math.max(left[1], right[1]);

        return result;
    }


    public static void main(String[] args) {

        Transaction[] transactions = {
                new Transaction("T105", "2026-12-15 10:30", 1500),
                new Transaction("T102", "2026-12-14 09:15", 2500),
                new Transaction("T108", "2026-12-15 10:30", 450),
                new Transaction("T101", "2026-12-13 11:00", 700),
                new Transaction("T110", "2026-12-14 12:00", 1200),
                new Transaction("T103", "2026-12-13 11:00", 1800),
                new Transaction("T106", "2026-12-16 08:45", 3200),
                new Transaction("T109", "2026-12-12 14:20", 900)

        };
        bruteforce(transactions);
        System.out.println();
        int[] comp = {0};
        int[] result = divide(transactions, 0, transactions.length - 1, comp);
        System.out.println("Divide and Conquer Result");
        System.out.println("Minimum Amount : " + result[0]);
        System.out.println("Maximum Amount : " + result[1]);
        System.out.println("Comparisons     : " + comp[0]);
    }
}

/**
 * Task 5 OUTPUT
 *
 * Brute Force Result
 * Minimum Amount : 450
 * Maximum Amount : 3200
 * Comparisons     : 14
 *
 * Divide and Conquer Result
 * Minimum Amount : 450
 * Maximum Amount : 3200
 * Comparisons     : 10
 *
 * time complexity for both brute force and divide-and-conquer O(n)
 * divide-and-conquer uses O(log n) recursion stack.
 */