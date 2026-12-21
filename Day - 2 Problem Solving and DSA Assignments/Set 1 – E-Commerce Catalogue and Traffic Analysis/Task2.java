package com.hexaware.set1;

import java.util.HashMap;

public class Task2 {

    static class Node {
        int sku;
        Node next;

        Node(int sku) {
            this.sku = sku;
        }
    }

    static class HashTable {

        Node[] table = new Node[5];
        int hash(int sku) {
            return sku % 5;
        }
        void insert(int sku) {
            int index = hash(sku);
            Node newNode = new Node(sku);
            newNode.next = table[index];
            table[index] = newNode;
        }

        boolean search(int sku) {
            int index = hash(sku);
            Node temp = table[index];
            while (temp != null) {
                if (temp.sku == sku) {
                    return true;
                }
                temp = temp.next;
            }
            return false;
        }

        void display() {
            for (int i = 0; i < table.length; i++) {
                System.out.print(i + " : ");
                Node temp = table[i];
                while (temp != null) {
                    System.out.print(temp.sku + " -> ");
                    temp = temp.next;
                }
                System.out.println("null");
            }
        }
    }

    public static void main(String[] args) {
        int[] skus = {101, 102, 103, 104, 105, 106, 107, 108, 109, 110};
        HashTable ht = new HashTable();
        HashMap<Integer, String> map = new HashMap<>();
        for (int sku : skus) {
            ht.insert(sku);
        }
        for (int sku : skus) {
            map.put(sku, "Product " + sku);
        }
        System.out.println("Custom Hash Table:");
        ht.display();
        System.out.println("\nChaining Collision Example:");
        System.out.println("101 and 106 both use index: " + (101 % 5));
        int key = 106;
        System.out.println("\nCustom Hash Table Search:");
        System.out.println(key + " Found: " + ht.search(key));
        System.out.println("\nHashMap Search:");
        System.out.println(key + " Found: " + map.containsKey(key));
        int searchKey = 109;
        long start1 = System.nanoTime();
        boolean result1 = ht.search(searchKey);
        long end1 = System.nanoTime();
        long start2 = System.nanoTime();
        boolean result2 = map.containsKey(searchKey);
        long end2 = System.nanoTime();
        System.out.println("\nLookup Time Comparison:");
        System.out.println("Chaining Result: " + result1);
        System.out.println("Chaining Time: " + (end1 - start1) + " ns");
        System.out.println("HashMap Result: " + result2);
        System.out.println("HashMap Time: " + (end2 - start2) + " ns");
    }
}

/**
 * OUTPUT
 *
 * Custom Hash Table:
 * 0 : 110 -> 105 -> null
 * 1 : 106 -> 101 -> null
 * 2 : 107 -> 102 -> null
 * 3 : 108 -> 103 -> null
 * 4 : 109 -> 104 -> null
 *
 * Chaining Collision Example:
 * 101 and 106 both use index: 1
 *
 * Custom Hash Table Search:
 * 106 Found: true
 *
 * HashMap Search:
 * 106 Found: true
 *
 * Lookup Time Comparison:
 * Chaining Result: true
 * Chaining Time: 2774 ns
 * HashMap Result: true
 * HashMap Time: 2238 ns
 *
 * Array: Stores the hash table buckets.
 * Linked List: Handles collisions using chaining.
 * HashMap: Stores SKU as the key and product information as the value.
 * Hash function: sku % 5 calculates the bucket index.
 */