package com.hexaware.set3;

import java.util.HashSet;
public class Task3 {

    public static void main(String[] args) {

        int[] patient = {101, 102, 103, 101, 104, 102, 101, 103};
        int[] slot = {10, 11, 12, 10, 13, 15, 12, 12};
        HashSet<String> bookings = new HashSet<>();
        for (int i = 0; i < patient.length; i++) {
            String key = patient[i] + "-" + slot[i];
            if (bookings.contains(key)) {
                System.out.println("Duplicate Booking: Patient " + patient[i] + " Slot " + slot[i]);
            } else {
                bookings.add(key);
                System.out.println("Booking Accepted: Patient " + patient[i] + " Slot " + slot[i]);
            }
        }
    }
}

/**
 * Task 3 OUTPUT
 *
 * Booking Accepted: Patient 101 Slot 10
 * Booking Accepted: Patient 102 Slot 11
 * Booking Accepted: Patient 103 Slot 12
 * Duplicate Booking: Patient 101 Slot 10
 * Booking Accepted: Patient 104 Slot 13
 * Booking Accepted: Patient 102 Slot 15
 * Booking Accepted: Patient 101 Slot 12
 * Duplicate Booking: Patient 103 Slot 12
 *
 * We used a HashSet to detect duplicate bookings.
 * Each booking is identified using a combination of Patient ID and Slot ID.
 * If the combination already exists, it is identified as a duplicate.
 *
 * A List requires checking each existing booking one by one using a loop.
 * Searching for one booking takes O(n) time.
 * Checking n bookings can take O(n²) time.
 * HashSet provides O(1) average-time searching and insertion.
 */
