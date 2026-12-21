
package com.hexaware.set2;

public class Task1 {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node root = null;
    
    static Node insert(Node root, int id) {
        if (root == null) {
            return new Node(id);
        }
        if (id < root.data) {
            root.left = insert(root.left, id);
        } else if (id > root.data) {
            root.right = insert(root.right, id);
        }
        return root;
    }

    static boolean search(Node root, int id) {
        if (root == null) {
            return false;
        }
        if (root.data == id) {
            return true;
        }
        if (id < root.data) {
            return search(root.left, id);
        }
        return search(root.right, id);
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

        int[] claims = { 105, 103, 108, 101, 104,107, 110, 102, 106, 109};

        for (int id : claims) {
            root = insert(root, id);
        }

        System.out.println("Inorder Traversal:");
        inorder(root);

        System.out.println("\n\nPreorder Traversal:");
        preorder(root);

        System.out.println("\n\nPostorder Traversal:");
        postorder(root);

        System.out.println("\n\nSearch Claim 107: "+ search(root, 107));

        System.out.println("Search Claim 999: " + search(root, 999));
    }
}


OUTPUT:

Inorder Traversal:
101 102 103 104 105 106 107 108 109 110

Preorder Traversal:
105 103 101 102 104 108 107 106 110 109

Postorder Traversal:
102 101 104 103 106 107 109 110 108 105

Search Claim 107: true
Search Claim 999: false
