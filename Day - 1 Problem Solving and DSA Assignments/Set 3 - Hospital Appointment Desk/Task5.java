package com.hexaware.set3;

public class Task5 {

    static class Appointment {
        int start, end;
        Appointment(int s, int e) {
            start = s;
            end = e;
        }
    }

    static int nonoverlap(Appointment[] a, int i) {
        for (int j = i - 1; j >= 0; j--) {
            if (a[j].end <= a[i].start)
                return j;
        }
        return -1;
    }

    static void sort(Appointment[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j].end < a[min].end)
                    min = j;
            }

            Appointment temp = a[i];
            a[i] = a[min];
            a[min] = temp;
        }
    }

    static int dp(Appointment[] a) {
        sort(a);
        int n = a.length;
        int[] res = new int[n];
        res[0] = 1;
        for (int i = 1; i < n; i++) {
            int prev = nonoverlap(a, i);
            res[i] = Math.max(prev != -1 ? res[prev] + 1 : 1, res[i - 1]);
        }
        return res[n - 1];
    }

    static int greedy(Appointment[] a) {
        sort(a);
        int count = 0;
        int lastend = -1;
        System.out.println("Greedy Selected Appointments:");
        for (Appointment x : a) {
            if (x.start >= lastend) {
                System.out.println(x.start + " - " + x.end);
                count++;
                lastend = x.end;
            }
        }
        return count;
    }

    public static void main(String[] args) {

        Appointment[] a = {new Appointment(1, 4), new Appointment(3, 5),
                new Appointment(0, 6), new Appointment(5, 7),
                new Appointment(8, 9), new Appointment(5, 9) };

        Appointment[] b = new Appointment[a.length];
        for (int i = 0; i < a.length; i++) {
            b[i] = new Appointment(a[i].start, a[i].end);
        }

        System.out.println("DP Maximum Appointments: " + dp(a));
        System.out.println("Greedy Maximum Appointments: " + greedy(b));
    }
}

/**
 * Task 5 OUTPUT
 *
 * DP Selected Appointments:
 * 1 - 4
 * 5 - 7
 * 8 - 9
 * DP Maximum Appointments: 3
 *
 * Greedy Selected Appointments:
 * 1 - 4
 * 5 - 7
 * 8 - 9
 * Greedy Maximum Appointments: 3
 *
 * Both algorithms selected three non-overlapping appointments: 1–4, 5–7, and 8–9.
 * Therefore, both achieved the maximum number of appointments for the given input.
 *
 * Dynamic Programming (DP): Solves a problem by breaking it into smaller subproblems
 * and storing their results to avoid repeated calculations.
 *
 * Greedy Algorithm: Selects the best choice at each step to achieve an optimal solution.
 *
 * Non-overlapping Appointments: Appointments that do not conflict with each other
 * in any of their time slots.
 */