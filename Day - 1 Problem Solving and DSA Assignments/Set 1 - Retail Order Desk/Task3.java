package com.hexaware.set1;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class Task3 {
    public static List<Order> findDuplicates(List<Order> orders) {
        Set<String> seen = new HashSet<>();
        List<Order> duplicates = new ArrayList<>();

        for (Order order : orders) {
            LocalDateTime minute = order.getCreatedAt().truncatedTo(ChronoUnit.MINUTES);
            String key = order.getCustomerId() + "|" + order.getAmount() + "|" + minute;

            if (!seen.add(key)) {
                duplicates.add(order);
            }
        }
        return duplicates;
    }
    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        orders.add(new Order(101, 5001, 249.50, LocalDateTime.parse("2026-12-16 10:15", formatter)));
        orders.add(new Order(102, 5002, 89.99,  LocalDateTime.parse("2026-12-16 11:05", formatter)));
        orders.add(new Order(103, 5001, 249.50, LocalDateTime.parse("2026-12-16 10:15", formatter)));
        orders.add(new Order(104, 5003, 120.75, LocalDateTime.parse("2026-12-16 13:45", formatter)));
        orders.add(new Order(105, 5004, 310.20, LocalDateTime.parse("2026-12-16 14:10", formatter)));
        orders.add(new Order(106, 5002, 89.99,  LocalDateTime.parse("2026-12-16 11:05", formatter)));
        orders.add(new Order(107, 5001, 249.50, LocalDateTime.parse("2026-12-16 10:16", formatter)));
        orders.add(new Order(108, 5005, 799.99, LocalDateTime.parse("2026-12-16 16:40", formatter)));
        orders.add(new Order(109, 5004, 310.20, LocalDateTime.parse("2026-12-16 14:10", formatter)));
        orders.add(new Order(110, 5006, 640.00, LocalDateTime.parse("2026-12-16 18:20", formatter)));

        //Task 3 - HashSet To Find Duplicate Records
        System.out.println("Initial Orders Size: "+orders.size());

        long start = System.nanoTime();
        List<Order> duplicate_records = findDuplicates(orders);
        long end = System.nanoTime();

        System.out.println("\nExecution Time: " + ((end - start) / 1_000_000.0) + " ms");
        System.out.println("Duplicate Orders Size: " + duplicate_records.size()+"\n");

        for(Order order : duplicate_records){
            order.display();
        }
    }
}

/**
 * Task - 3 OUPUT
 * Initial Orders Size: 10
 *
 * Execution Time: 17.826849 ms
 * Duplicate Orders Size: 3
 *
 * Order Id : 103 Customer Id : 5001 Amount : 249.5 Created At : 2026-12-16T10:15
 * Order Id : 106 Customer Id : 5002 Amount : 89.99 Created At : 2026-12-16T11:05
 * Order Id : 109 Customer Id : 5004 Amount : 310.2 Created At : 2026-12-16T14:10
 */