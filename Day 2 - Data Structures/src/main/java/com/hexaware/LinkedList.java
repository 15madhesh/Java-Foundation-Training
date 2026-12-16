package com.hexaware;

public class LinkedList {
    public static Node head = null;
    public static void insertatend( int n){
        Node newnode  = new Node(n);
        if(head == null){
            head = newnode;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newnode;
    }
    public static void insertatstart( int n){
        Node newnode = new Node(n);
        newnode.next = head;
        head = newnode;
    }
    public static void print(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.value+" ---> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public static boolean search(int target){
        Node temp = head;
        while(temp != null){
            if(temp.value == target) return true;
            temp = temp.next;
        }
        return false;
    }
    public static void insertatpos(int pos,int val){
        Node newnode = new Node(val);
        Node temp = head;
        int i = 1;
        while(i != pos){
            i++;
            if(i == pos) break;
            temp = temp.next;
        }
        newnode.next = temp.next;
        temp.next = newnode;
    }
    public static void deleteatend() {
        if (head == null) {
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }
    public static void deleteatstart() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        head = head.next;
    }
    public static void deleteatpos(int pos) {
        if (head == null) {
            return;
        }
        if (pos == 1) {
            head = head.next;
            return;
        }
        Node temp = head;
        for (int i = 1; i < pos - 1; i++) {
            if (temp.next == null) {
                System.out.println("Invalid position");
                return;
            }
            temp = temp.next;
        }
        if (temp.next == null) {
            System.out.println("Invalid position");
            return;
        }
        temp.next = temp.next.next;
    }
}
