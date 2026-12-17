package com.hexaware.set2;

import java.time.LocalDateTime;

public class Task2 {

    public static int insertionSort(Transaction[] arr) {
        int comp = 0;
        for (int i = 1; i < arr.length; i++) {
            Transaction temp = arr[i];
            int j = i - 1;
            while (j >= 0) {
                comp++;
                if (arr[j].date.compareTo(temp.date) > 0) {
                    arr[j + 1] = arr[j];
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = temp;
        }
        System.out.println("Insertion Sort Comparisons: " + comp);
        return comp;
    }
    public static void mergeSort(
            Transaction[] arr, int low, int high, int[] comp) {

        if (low < high) {
            int mid = (low + high) / 2;
            mergeSort(arr, low, mid, comp);
            mergeSort(arr, mid + 1, high, comp);
            merge(arr, low, mid, high, comp);
        }
    }

    public static void merge(
            Transaction[] arr, int low, int mid, int high,
            int[] comp) {

        int n1 = mid - low + 1;
        int n2 = high - mid;
        Transaction[] left = new Transaction[n1];
        Transaction[] right = new Transaction[n2];

        for (int i = 0; i < n1; i++)
            left[i] = arr[low + i];
        for (int j = 0; j < n2; j++)
            right[j] = arr[mid + 1 + j];
        int i = 0, j = 0, k = low;

        while (i < n1 && j < n2) {
            comp[0]++;
            if (left[i].date.compareTo(right[j].date) <= 0) {
                arr[k] = left[i];
                i++;
            } else {
                arr[k] = right[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            arr[k] = left[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = right[j];
            j++;
            k++;
        }
    }
    public static void display(Transaction[] arr) {
        System.out.println("\nID\tDATE\t\t\tAMOUNT");
        for (Transaction t : arr) {
            System.out.println( t.id + "\t" + t.date + "\t" + t.amt );
        }
    }
    public static void main(String[] args){

        Transaction[] transactions = { new Transaction("T105", "2026-12-15 10:30", 1500),
                new Transaction("T102", "2026-12-14 09:15", 2500),
                new Transaction("T108", "2026-12-15 10:30", 450),
                new Transaction("T101", "2026-12-13 11:00", 700),
                new Transaction("T110", "2026-12-14 12:00", 1200),
                new Transaction("T103", "2026-12-13 11:00", 1800),
                new Transaction("T106", "2026-12-16 08:45", 3200),
                new Transaction("T109", "2026-12-12 14:20", 900) };
        Transaction[] copy =transactions.clone();
        insertionSort(transactions);
        int[] comp = {0};
        mergeSort(copy,0,copy.length-1 , comp);
        System.out.println("Insertion sort: ");
        display(transactions);
        System.out.println("Merge sort Comparison:     "+comp[0]);
        display(copy);
    }
}

/**
 * task 2 output
 *
 * Insertion Sort Comparisons: 21
 * Insertion sort:
 *
 * ID	    DATE			    AMOUNT
 * T109	    2026-12-12 14:20	900
 * T101 	2026-12-13 11:00	700
 * T103 	2026-12-13 11:00	1800
 * T102	    2026-12-14 09:15	2500
 * T110	    2026-12-14 12:00	1200
 * T105	    2026-12-15 10:30	1500
 * T108	    2026-12-15 10:30	450
 * T106	    2026-12-16 08:45	3200
 *
 * Merge sort Comparison:     17
 * Merge sort:
 *
 * ID	    DATE			    AMOUNT
 * T109	    2026-12-12 14:20	900
 * T101	    2026-12-13 11:00	700
 * T103 	2026-12-13 11:00	1800
 * T102	    2026-12-14 09:15	2500
 * T110	    2026-12-14 12:00	1200
 * T105	    2026-12-15 10:30	1500
 * T108 	2026-12-15 10:30	450
 * T106 	2026-12-16 08:45	3200
 *
 *
 /*
 Both of the methods are stable because,

 Insertion Sort: arr[j].date.compareTo(temp.date) > 0

 It uses  (>), not >=. When it encounters a transaction with the same timestamp as the key, it stops shifting.
 herefore, the earlier transaction remains before the later one.

 Merge Sort: left[i].date.compareTo(right[j].date) <= 0

 It uses  (<=). When transactions in the left and right halves have the same timestamp,
 it always copies the left-side transaction first, preserving the original order.

 Why Stability Matters?

 In real banking systems, multiple transactions can share the same posting timestamp.

 Maintaining Transaction Sequence:
 If two transactions have the same timestamp, such as T105 and T108, stable
 sorting preserves their original order in the customer's bank statement.

 Accurate Balance Calculation:
 When a deposit and withdrawal share the same timestamp, preserving their original sequence
 helps maintain consistent transaction processing and avoids unexpected differences in
 running balances.

 Example:
 Original Order:
 T105 -> 2026-12-15 10:30
 T108 -> 2026-12-15 10:30

 After Insertion Sort:
 T105 -> 2026-12-15 10:30
 T108 -> 2026-12-15 10:30

 After Merge Sort:
 T105 -> 2026-12-15 10:30
 T108 -> 2026-12-15 10:30

 Both Insertion Sort and Merge Sort are stable sorting algorithms. They maintain the original
 order oftransactions with identical timestamps, ensuring consistent bank statements and
 reliable transaction auditing.
 */
