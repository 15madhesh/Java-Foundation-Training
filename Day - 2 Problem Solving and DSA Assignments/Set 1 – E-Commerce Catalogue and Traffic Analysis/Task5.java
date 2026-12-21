package com.hexaware.set1;

public class Task5 {

    public static void main(String[] args) {

        int[] orders = {100, 150, 200, 250, 300, 350, 400, 450, 500, 550};
        int target = 600;
        int left = 0;
        int right = orders.length - 1;

        System.out.println("Gift Card Value: " + target);
        System.out.println("Matching Order Pairs:");
        boolean found = false;
        while (left < right) {
            int sum = orders[left] + orders[right];
            if (sum == target) {
                System.out.println(orders[left] + " + " + orders[right] + " = " + target);
                found = true;
                left++;
                right--;
            }
            else if (sum < target) {
                left++;
            }
            else {
                right--;
            }
        }
        if (!found) {
            System.out.println("No matching pairs found.");
        }
    }
}

/**
 * OUTPUT
 *
 * Gift Card Value: 600
 * Matching Order Pairs:
 * 100 + 500 = 600
 * 150 + 450 = 600
 * 200 + 400 = 600
 * 250 + 350 = 600
 *
 * Two Pointers checks pairs from both ends.
 * If the sum is small, increase the left pointer.
 * If the sum is large, decrease the right pointer.
 * This avoids checking every possible pair.
 */