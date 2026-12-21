package com.hexaware.set3;

public class Task1 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node root = null;

    static Node insert(Node root, int code) {

        if (root == null) {
            return new Node(code);
        }

        if (code < root.data) {
            root.left = insert(root.left, code);
        } else if (code > root.data) {
            root.right = insert(root.right, code);
        }

        return root;
    }

    static boolean search(Node root, int code) {

        if (root == null) {
            return false;
        }

        if (root.data == code) {
            return true;
        }

        if (code < root.data) {
            return search(root.left, code);
        }

        return search(root.right, code);
    }

    static void inorder(Node root) {

        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    static int height(Node root) {

        if (root == null) {
            return -1;
        }

        int left = height(root.left);
        int right = height(root.right);

        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {

        int[] hubs = { 50, 30, 70, 20, 40, 60, 80, 10, 35, 65 };

        for (int code : hubs) {
            root = insert(root, code);
        }

        System.out.println("Hub Codes in Sorted Order:");
        inorder(root);

        System.out.println("\n\nSearch Hub 60: " + search(root, 60));
        System.out.println("Search Hub 90: " + search(root, 90));
        System.out.println("\nHeight of BST: " + height(root));

        Node sortedRoot = null;
        int[] sorted = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };

        for (int code : sorted) {
            sortedRoot = insert(sortedRoot, code);
        }

        System.out.println("Height with Sorted Input: " + height(sortedRoot));
    }
}


OUTPUT:

Hub Codes in Sorted Order:
10 20 30 35 40 50 60 65 70 80

Search Hub 60: true
Search Hub 90: false

Height of BST: 3
Height with Sorted Input: 9

BST stores hub codes in a tree structure.
Insert adds a hub code in the correct position.
Search checks whether a hub exists.
Inorder displays hub codes in ascending order.
Height calculates the longest path from root to leaf.


If we insert values in sorted order, every new value goes to the right side. 
The BST becomes skewed like a linked list.
For 10 sorted values, height becomes 9 instead of 3.
