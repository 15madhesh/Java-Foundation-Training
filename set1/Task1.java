package com.hexaware.set1;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Task1 {
    public static boolean LinearSearch(List<Order> orders, int order_id) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getOrderId() == order_id) {
                return true;
            }
        }
        return false;
    }

    public static boolean BinarySearch(List<Order> orders, int order_id) {
        int low = 0;
        int high = orders.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int mid_order_id = orders.get(mid).getOrderId();
            if (mid_order_id == order_id) {
                return true;
            } else if (mid_order_id < order_id) {
                low = mid + 1;
            } else if (mid_order_id > order_id) {
                high = mid - 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        orders.add(new Order(101, 5001, 249.50, LocalDateTime.parse("2026-12-16 10:15", formatter)));
        orders.add(new Order(102, 5002, 89.99, LocalDateTime.parse("2026-12-16 11:05", formatter)));
        orders.add(new Order(103, 5001, 450.00, LocalDateTime.parse("2026-12-16 12:30", formatter)));
        orders.add(new Order(104, 5003, 120.75, LocalDateTime.parse("2026-12-16 13:45", formatter)));
        orders.add(new Order(105, 5004, 310.20, LocalDateTime.parse("2026-12-16 14:10", formatter)));
        orders.add(new Order(106, 5002, 55.00, LocalDateTime.parse("2026-12-16 15:25", formatter)));
        orders.add(new Order(107, 5005, 799.99, LocalDateTime.parse("2026-12-16 16:40", formatter)));
        orders.add(new Order(108, 5003, 199.50, LocalDateTime.parse("2026-12-16 17:55", formatter)));
        orders.add(new Order(109, 5006, 640.00, LocalDateTime.parse("2026-12-16 18:20", formatter)));
        orders.add(new Order(110, 5004, 15.25, LocalDateTime.parse("2026-12-16 19:50", formatter)));

        for (Order order : orders) {
            order.display();
        }

        //Task - 1 Linear Search , Binary search
        long startTime = System.nanoTime();
        int order_id = 108;
        System.out.println("\nLinear Search Result For Order Id " + order_id + " : "
                + (LinearSearch(orders, order_id) ? "Found " : "Not Found "));
        long endTime = System.nanoTime();
        long nano = endTime - startTime;
        double ms = nano / 1_000_000.0;
        System.out.println("Linear Search Time Execution : " + ms);

        startTime = System.nanoTime();
        order_id = 108;
        System.out.println("\nBinary Search Result for Order Id " + order_id + " : "
                + (BinarySearch(orders, order_id) ? "Found " : "Not Found "));
        endTime = System.nanoTime();
        nano = endTime - startTime;
        ms = nano / 1_000_000.0;
        System.out.println("Binary Search Time Execution : " + ms);
    }
}
        /**
         * Task - 1 OUTPUT :
         * Order Id : 101 Customer Id : 5001 Amount : 249.5 Created At : 2026-12-16T10:15
         * Order Id : 102 Customer Id : 5002 Amount : 89.99 Created At : 2026-12-16T11:05
         * Order Id : 103 Customer Id : 5001 Amount : 450.0 Created At : 2026-12-16T12:30
         * Order Id : 104 Customer Id : 5003 Amount : 120.75 Created At : 2026-12-16T13:45
         * Order Id : 105 Customer Id : 5004 Amount : 310.2 Created At : 2026-12-16T14:10
         * Order Id : 106 Customer Id : 5002 Amount : 55.0 Created At : 2026-12-16T15:25
         * Order Id : 107 Customer Id : 5005 Amount : 799.99 Created At : 2026-12-16T16:40
         * Order Id : 108 Customer Id : 5003 Amount : 199.5 Created At : 2026-12-16T17:55
         * Order Id : 109 Customer Id : 5006 Amount : 640.0 Created At : 2026-12-16T18:20
         * Order Id : 110 Customer Id : 5004 Amount : 15.25 Created At : 2026-12-16T19:50
         *
         * Linear Search Result For Order Id 108 : Found
         * Linear Search Time Execution : 3.901369
         *
         * Binary Search Result for Order Id 108 : Found
         * Binary Search Time Execution : 0.245342
         *
         * Linear Search Result For Order Id 104 : Found
         * Linear Search Time Execution : 5.538298
         *
         * Binary Search Result for Order Id 104 : Found
         * Binary Search Time Execution : 0.246691
         */