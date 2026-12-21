package com.hexaware.set2;

public class Task4 {

    public static void main(String[] args) {

        int[] claims = { 80, 120, 130, 90, 150, 160, 170, 110, 95, 140 };
        int start = 0;
        int maxLength = 0;
        int maxStart = 0;

        for (int i = 0; i < claims.length; i++) {
            if (claims[i] > 100) {
                int length = i - start + 1;
                if (length > maxLength) {
                    maxLength = length;
                    maxStart = start;
                }
            } else {
                start = i + 1;
            }
        }

        System.out.println("Daily Claim Counts:");
        for (int x : claims) {
            System.out.print(x + " ");
        }
        System.out.println("\n\nLongest Run of Claims Above 100:");
        for (int i = maxStart;
             i < maxStart + maxLength; i++) {
            System.out.print(claims[i] + " ");
        }

        System.out.println("\nLongest Run: " + maxLength + " days");
        System.out.println("Starting Day: " + (maxStart + 1));
        System.out.println("Ending Day: " + (maxStart + maxLength));
    }
}


OUTPUT:

Daily Claim Counts:
80 120 130 90 150 160 170 110 95 140
Longest Run of Claims Above 100:
150 160 170 110
Longest Run: 4 days
Starting Day: 5
Ending Day: 8

Array stores daily claim counts.
Sliding Window tracks consecutive days with more than 100 claims.
If a day has 100 or fewer claims, the current window is reset.
