package com.hexaware.set3;

public class Task4 {

    public static void main(String[] args) {

        int[] parcels = { 100, 120, 150, 180, 200, 250, 300, 280, 190, 160 };
        int k = 4;

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += parcels[i];
        }

        int maxSum = sum;
        int start = 0;

        for (int i = k; i < parcels.length; i++) {
            sum = sum + parcels[i] - parcels[i - k];
            if (sum > maxSum) {
                maxSum = sum;
                start = i - k + 1;
            }
        }
        double average = (double) maxSum / k;
        System.out.println("Hourly Parcel Counts:");
        for (int x : parcels) {
            System.out.print(x + " ");
        }
        System.out.println("\n\nBusiest 4-Hour Window:");

        for (int i = start; i < start + k; i++) {
            System.out.print(parcels[i] + " ");
        }
        System.out.println("\nMaximum Parcels: " + maxSum);
        System.out.println("Highest Average: " + average);
        System.out.println("Starting Hour: " + (start + 1));
        System.out.println("Ending Hour: " + (start + k));
    }
}


OUTPUT:

Hourly Parcel Counts:
100 120 150 180 200 250 300 280 190 160

Busiest 4-Hour Window:
200 250 300 280

Maximum Parcels: 1030
Highest Average: 257.5
Starting Hour: 5
Ending Hour: 8

Sliding Window maintains four consecutive hours.
Add the next value and remove the previous value.
Maximum sum gives the highest average because the window size is fixed at four.
