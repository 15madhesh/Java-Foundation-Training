package com.hexaware.set2;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;

public class Task3 {
    static class Transaction {
        String id;
        String accountNo;
        int amt;
        String merchant;
        LocalDateTime date;

        public Transaction(String id, String accountNo, int amt,
                           String merchant, LocalDateTime date) {
            this.id = id;
            this.accountNo = accountNo;
            this.amt = amt;
            this.merchant = merchant;
            this.date = date;
        }
    }
    public static void detectDuplicates(Transaction[] arr) {
        HashMap<String, ArrayList<Transaction>> map = new HashMap<>();
        for (Transaction current : arr) {
            String key = current.accountNo + "_" + current.amt + "_" + current.merchant;
            ArrayList<Transaction> list = map.getOrDefault(key, new ArrayList<>());
            for (Transaction previous : list) {
                long seconds = Math.abs(Duration.between(previous.date, current.date).getSeconds());
                if (seconds <= 60) {
                    System.out.println("Duplicate: " + previous.id + " and " + current.id + " | Difference: " + seconds + " seconds");
                }
            }
            list.add(current);
            map.put(key, list);
        }
    }
    public static void main(String[] args) {
        Transaction[] transactions = {
                new Transaction("T101", "5001", 1500, "Amazon", LocalDateTime.parse("2026-12-17T10:00:00")),
                new Transaction("T102", "5001", 1500, "Amazon", LocalDateTime.parse("2026-12-17T10:00:35")),
                new Transaction("T103", "5001", 1500, "Flipkart", LocalDateTime.parse("2026-12-17T10:00:40")),
                new Transaction("T104", "5002", 1500, "Amazon", LocalDateTime.parse("2026-12-17T10:00:45")),
                new Transaction("T106", "5001", 1500, "Amazon", LocalDateTime.parse("2026-12-17T10:00:50")),
                new Transaction("T107", "5001", 2000, "Amazon", LocalDateTime.parse("2026-12-17T10:01:00")),
                new Transaction("T108", "5002", 1500, "Amazon", LocalDateTime.parse("2026-12-17T10:00:55")),
                new Transaction("T105", "5001", 1500, "Amazon", LocalDateTime.parse("2026-12-17T10:02:00")) };
        detectDuplicates(transactions);
    }
}

/**
 * Task 3 - OUTPUT
 *
 * Duplicate: T101 and T102 | Difference: 35 seconds
 * Duplicate: T101 and T106 | Difference: 50 seconds
 * Duplicate: T102 and T106 | Difference: 15 seconds
 * Duplicate: T104 and T108 | Difference: 10 seconds
 *
 *
 * HashMap is used for efficient grouping and retrieval of transactions based on
 * account number, amount and merchant.
 * ArrayList is used to maintain multiple transactions within each group and
 * compare their timestamps.
 * This combination reduces unnecessary comparisons and helps identify duplicate transactions
 * occurring within 60 seconds.
 */