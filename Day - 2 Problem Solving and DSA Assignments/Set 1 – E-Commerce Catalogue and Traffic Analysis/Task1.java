package com.hexaware.set1;

public class Task1 {
    static class Node {
        String data;
        Node left, right;
        Node(String data) {
            this.data = data;
        }
    }
    static Node root = null;
    static Node insert(Node root, String data) {
        if (root == null) {
            return new Node(data);
        }
        if (data.compareTo(root.data) < 0) {
            root.left = insert(root.left, data);
        } else if (data.compareTo(root.data) > 0) {
            root.right = insert(root.right, data);
        }
        return root;
    }
    static boolean search(Node root, String key) {
        if (root == null) {
            return false;
        }
        if (root.data.equals(key)) {
            return true;
        }
        if (key.compareTo(root.data) < 0) {
            return search(root.left, key);
        }
        return search(root.right, key);
    }

    static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    static void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    static void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }
    public static void main(String[] args) {
        String[] categories = {"Electronics", "Books", "Clothing", "Beauty",
                "Furniture", "Grocery", "Sports", "Toys", "Mobile", "Laptop"};
        for (String category : categories) {
            root = insert(root, category);
        }
        System.out.println("Inorder Traversal:");
        inorder(root);
        System.out.println("\n\nPreorder Traversal:");
        preorder(root);
        System.out.println("\n\nPostorder Traversal:");
        postorder(root);
        System.out.println("\n\nSearch Electronics: " + search(root, "Electronics"));
        System.out.println("Search Shoes: " + search(root, "Shoes"));
    }
}

/**
 * OUTPUT
 *
 * Inorder Traversal:
 * Beauty Books Clothing Electronics Furniture Grocery Laptop Mobile Sports Toys
 *
 * Preorder Traversal:
 * Electronics Books Beauty Clothing Furniture Grocery Sports Mobile Laptop Toys
 *
 * Postorder Traversal:
 * Beauty Clothing Books Laptop Mobile Toys Sports Grocery Furniture Electronics
 *
 * Search Electronics: true
 * Search Shoes: false
 *
 * Search checks whether a category exists.
 * Inorder gives categories in alphabetical order.
 * Preorder visits the root before its children.
 * Postorder visits the root after its children.
 *
 * Time complexity:
 *      	    Average	        Worst
 * Insert	    O(log n)	    O(n)
 * Search	    O(log n)	    O(n)
 * Traversal	O(n)	        O(n)
 *
 */