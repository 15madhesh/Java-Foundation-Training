package com.hexaware.set3;

public class Task2 {

    static class Appointment {
        int patientId;
        int urgency;
        int arrivalTime;

        Appointment(int id, int u, int t) {
            patientId = id;
            urgency = u;
            arrivalTime = t;
        }
    }

    static boolean greater(Appointment a, Appointment b) {
        if (a.urgency != b.urgency)
            return a.urgency > b.urgency;
        return a.arrivalTime > b.arrivalTime;
    }
    static int selectionSort(Appointment[] a) {
        int swaps = 0;
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                if (greater(a[min], a[j]))
                    min = j;
            }
            if (min != i) {
                Appointment temp = a[i];
                a[i] = a[min];
                a[min] = temp;
                swaps++;
            }
        }
        return swaps;
    }

    static int quickSort(Appointment[] a, int low, int high) {
        if (low >= high)
            return 0;
        int i = low - 1;
        Appointment pivot = a[high];
        int swaps = 0;
        for (int j = low; j < high; j++) {
            if (!greater(a[j], pivot)) {
                i++;
                if (i != j) {
                    Appointment temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                    swaps++;
                }
            }
        }
        if (i + 1 != high) {
            Appointment temp = a[i + 1];
            a[i + 1] = a[high];
            a[high] = temp;
            swaps++;
        }
        int p = i + 1;
        swaps += quickSort(a, low, p - 1);
        swaps += quickSort(a, p + 1, high);
        return swaps;
    }
    static void display(Appointment[] a) {
        for (Appointment x : a) {
            System.out.println(x.patientId + "  " + x.urgency + "  " + x.arrivalTime);
        }
    }

    public static void main(String[] args) {
        Appointment[] a = {new Appointment(101, 3, 900),
                new Appointment(102, 1, 830), new Appointment(103, 2, 850),
                new Appointment(104, 1, 800), new Appointment(105, 3, 820),
                new Appointment(106, 2, 810), new Appointment(107, 1, 900),
                new Appointment(108, 2, 830) };

        Appointment[] b = new Appointment[a.length];
        for (int i = 0; i < a.length; i++) {
            b[i] = new Appointment(a[i].patientId, a[i].urgency, a[i].arrivalTime);
        }

        System.out.println("SELECTION SORT");
        long start = System.nanoTime();
        int s1 = selectionSort(a);
        long t1 = System.nanoTime() - start;

        display(a);

        System.out.println("Swaps: " + s1);
        System.out.println("Time: " + t1 + " ns");

        System.out.println("\nQUICK SORT");

        start = System.nanoTime();
        int s2 = quickSort(b, 0, b.length - 1);
        long t2 = System.nanoTime() - start;

        display(b);

        System.out.println("Swaps: " + s2);
        System.out.println("Time: " + t2 + " ns");
    }
}

/**
 * Task 2 OUTPUT
 *
 * SELECTION SORT
 * 104  1  800
 * 102  1  830
 * 107  1  900
 * 106  2  810
 * 108  2  830
 * 103  2  850
 * 105  3  820
 * 101  3  900
 * Swaps: 6
 * Time: 11415 ns
 *
 * QUICK SORT
 * 104  1  800
 * 102  1  830
 * 107  1  900
 * 106  2  810
 * 108  2  830
 * 103  2  850
 * 105  3  820
 * 101  3  900
 * Swaps: 8
 * Time: 18069 ns
 *
 *
 *
 * Both Selection Sort and Quick Sort arrange appointments according to urgency and arrival time.
 * Selection Sort repeatedly selects the smallest appointment,
 * whereas Quick Sort partitions the records around a pivot.
 * Both produce the same sorted result,
 * but Quick Sort generally performs better for larger datasets.
 */