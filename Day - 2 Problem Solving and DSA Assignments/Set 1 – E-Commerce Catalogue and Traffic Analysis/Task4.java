package com.hexaware.set1;

public class Task4 {

    public static void main(String[] args) {
        int[] requests = {100, 120, 150, 200, 180, 250, 300, 280, 190, 160};
        int k = 3;
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += requests[i];
        }
        int maxSum = sum;
        int start = 0;
        for (int i = k; i < requests.length; i++) {
            sum = sum + requests[i] - requests[i - k];
            if (sum > maxSum) {
                maxSum = sum;
                start = i - k + 1;
            }
        }
        System.out.println("Busiest 3-hour window:");
        for (int i = start; i < start + k; i++) {
            System.out.print(requests[i] + " ");
        }
        System.out.println("\nMaximum Requests: " + maxSum);
        System.out.println("Starting Hour: " + (start + 1));
        System.out.println("Ending Hour: " + (start + k));
    }
}

/**
 * OUTPUT
 *
 * Busiest 3-hour window:
 * 250 300 280
 * Maximum Requests: 830
 * Starting Hour: 6
 * Ending Hour: 8
 *
 * Array stores hourly request counts.
 * Sliding Window maintains the sum of 3 consecutive hours.
 * Instead of calculating the entire sum again,
 * it adds the next value and removes the previous value.
 */