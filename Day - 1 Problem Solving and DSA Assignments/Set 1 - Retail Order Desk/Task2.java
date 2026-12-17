package com.hexaware.set1;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Task2 {
    public static void BubbleSort(List<Order> orders){
        int n = orders.size();
        for(int i = 0;i < n - 1;i++){
            boolean swapped = false;
            for(int j = 0;j < n - i - 1;j++){
                if(orders.get(j).getAmount() < orders.get(j + 1).getAmount()){
                    Order t = orders.get(j);
                    orders.set(j, orders.get(j + 1));
                    orders.set(j + 1, t);
                    swapped = true;
                }
            }
            if(!swapped) break;
        }
    }
    public static void merge(List<Order> orders, List<Order> left,List<Order> right){
        int i = 0,j = 0;
        int k = 0;
        while(i < left.size() && j < right.size()){
            if(left.get(i).getAmount() >= right.get(j).getAmount()){
                orders.set(k++, left.get(i++));
            } else {
                orders.set(k++, right.get(j++));
            }
        }
        while(i < left.size()) orders.set(k++, left.get(i++));
        while(j < right.size()) orders.set(k++, right.get(j++));
    }
    public static void mergesort(List<Order> arr){
        if(arr.size() <= 1) return;
        int mid = arr.size() / 2;
        List<Order> left = new ArrayList<>(arr.subList(0, mid));
        List<Order> right = new ArrayList<>(arr.subList(mid, arr.size()));
        mergesort(left);
        mergesort(right);
        merge(arr, left , right);
    }
    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        orders.add(new Order(101, 5001, 249.50, LocalDateTime.parse("2026-12-16 10:15", formatter)));
        orders.add(new Order(105, 5002, 89.99, LocalDateTime.parse("2026-12-16 11:05", formatter)));
        orders.add(new Order(109, 5001, 450.00, LocalDateTime.parse("2026-12-16 12:30", formatter)));
        orders.add(new Order(125, 5003, 120.75, LocalDateTime.parse("2026-12-16 13:45", formatter)));
        orders.add(new Order(105, 5004, 310.20, LocalDateTime.parse("2026-12-16 14:10", formatter)));
        orders.add(new Order(123, 5002, 55.00, LocalDateTime.parse("2026-12-16 15:25", formatter)));
        orders.add(new Order(122, 5005, 799.99, LocalDateTime.parse("2026-12-16 16:40", formatter)));
        orders.add(new Order(138, 5003, 199.50, LocalDateTime.parse("2026-12-16 17:55", formatter)));
        orders.add(new Order(107, 5006, 640.00, LocalDateTime.parse("2026-12-16 18:20", formatter)));
        orders.add(new Order(116, 5004, 15.25, LocalDateTime.parse("2026-12-16 19:50", formatter)));

        for (Order order : orders) {
            order.display();
        }
        List<Order> copiedorders1 = new ArrayList<>(orders);
        List<Order> copiedorders2 = new ArrayList<>(orders);
        //Task - 2 for O(n^2) - Bubble Sort ,O(n log n) - Merge Sort , Built - in Sort
        long startTime = System.nanoTime();
        BubbleSort(orders);
        long endTime = System.nanoTime();

        System.out.println("\nBubble sort Result :");
        System.out.println("Rank    Order ID    Amount");
        for (int i = 0;i < orders.size();i++){
            System.out.println((i + 1)+"        "+orders.get(i).orderid+"       "+orders.get(i).amount);
        }
        long nano = endTime - startTime;
        double ms = nano / 1_000_000.0;
        System.out.println("Bubble Sort Time Execution : " + ms);

        startTime = System.nanoTime();
        mergesort(copiedorders1);
        endTime = System.nanoTime();

        System.out.println("\nMerge sort Result :");
        System.out.println("Rank    Order ID    Amount");
        for (int i = 0;i < orders.size();i++){
            System.out.println((i + 1)+"        "+orders.get(i).orderid+"       "+orders.get(i).amount);
        }
        nano = endTime - startTime;
        ms = nano / 1_000_000.0;
        System.out.println("Merge Sort Time Execution : " + ms);

        copiedorders2.sort(Comparator.comparing(Order::getAmount).reversed());
        startTime = System.nanoTime();
        mergesort(copiedorders1);
        endTime = System.nanoTime();

        System.out.println("\nBuilt-in Sort Result :");
        System.out.println("Rank    Order ID    Amount");
        for (int i = 0;i < orders.size();i++){
            System.out.println((i + 1)+"        "+orders.get(i).orderid+"       "+orders.get(i).amount);
        }
        nano = endTime - startTime;
        ms = nano / 1_000_000.0;
        System.out.println("Built-in Sort Time Execution : " + ms);
    }
}


/*
Initial Array:
[101:249.50, 105:89.99, 109:450.00, 125:120.75, 105:310.20, 123:55.00, 122:799.99, 138:199.50, 107:640.00, 116:15.25]

Bubble Sort (bubbleSort)
Each pass moves the largest remaining amount towards the beginning
by comparing adjacent elements. Sorting order: Descending.

Pass 1 (i = 0):
[101:249.50, 109:450.00, 125:120.75, 105:310.20,105:89.99, 122:799.99, 138:199.50, 107:640.00, 123:55.00, 116:15.25]
(799.99 moves towards the beginning through adjacent swaps)

Pass 2 (i = 1):
[109:450.00, 101:249.50, 105:310.20, 125:120.75, 122:799.99, 138:199.50, 107:640.00, 105:89.99, 123:55.00, 116:15.25]
(799.99 moves further towards the beginning)

Pass 3 (i = 2):
[109:450.00, 105:310.20, 101:249.50, 122:799.99, 138:199.50, 107:640.00, 125:120.75, 105:89.99, 123:55.00, 116:15.25]
(799.99 continues moving towards the beginning)

Merge Sort (mergeSort)
Recursive divide-and-conquer (m = (l + r) / 2).
Sorting order: Descending.

Merge 1 (indices 0..1): [101:249.50] + [105:89.99] -> [101:249.50, 105:89.99]
Array: [101:249.50, 105:89.99, 109:450.00, 125:120.75,  105:310.20, 123:55.00, 122:799.99, 138:199.50,  107:640.00, 116:15.25]

Merge 2 (indices 0..2): [101:249.50, 105:89.99] + [109:450.00] -> [109:450.00, 101:249.50, 105:89.99]
Array: [109:450.00, 101:249.50, 105:89.99, 125:120.75,  105:310.20, 123:55.00, 122:799.99, 138:199.50,  107:640.00, 116:15.25]

Merge 3 (indices 3..4): [125:120.75] + [105:310.20] -> [105:310.20, 125:120.75]
Array: [109:450.00, 101:249.50, 105:89.99, 105:310.20,  125:120.75, 123:55.00, 122:799.99, 138:199.50,  107:640.00, 116:15.25]

Built-in Sort (Arrays.sort)
Java uses an adaptive stable sorting implementation (TimSort) for object arrays.
Assuming descending amount comparator, the initial descending run is [101:249.50, 105:89.99].

Pass 1 (insert 109:450.00): [109:450.00, 101:249.50, 105:89.99, 125:120.75,  105:310.20, 123:55.00, 122:799.99, 138:199.50, 107:640.00, 116:15.25]

Pass 2 (insert 125:120.75): [109:450.00, 101:249.50, 125:120.75, 105:89.99,  105:310.20, 123:55.00, 122:799.99, 138:199.50, 107:640.00, 116:15.25]

Pass 3 (insert 105:310.20): [109:450.00, 105:310.20, 101:249.50, 125:120.75,  105:89.99, 123:55.00, 122:799.99, 138:199.50,  107:640.00, 116:15.25]

Final Sorted Result (Descending):
Rank    Order ID    Amount
1       122         799.99
2       107         640.00
3       109         450.00
4       105         310.20
5       101         249.50
6       138         199.50
7       125         120.75
8       105         89.99
9       123         55.00
10      116         15.25

*/

