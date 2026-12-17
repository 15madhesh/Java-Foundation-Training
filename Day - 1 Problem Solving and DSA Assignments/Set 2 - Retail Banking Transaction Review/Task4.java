package com.hexaware.set2;

public class Task4 {

    static class Stack {
        int[] a = new int[10];
        int top = -1;
        void push(int x) {
            if (top == a.length - 1) {
                return;
            }
            a[++top] = x;
        }
        int pop() {
            if (top == -1) {
                return -1;
            }
            return a[top--];
        }

        void display() {
            System.out.print("Stack: ");
            for (int i = top; i >= 0; i--) {
                System.out.print(a[i] + " ");
            }
            System.out.println();
        }
    }

    static class Queue {
        int[] a = new int[10];
        int front = 0, rear = 0;

        void enqueue(int x) {
            if (rear == a.length) {
                return;
            }
            a[rear++] = x;
        }

        int dequeue() {
            if (front == rear) {
                return -1;
            }
            return a[front++];
        }

        void display() {
            System.out.print("Queue: ");
            for (int i = front; i < rear; i++) {
                System.out.print(a[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println("QUEUE - MANUAL REVIEW");
        Queue q = new Queue();
        q.enqueue(101);
        q.enqueue(102);
        q.enqueue(103);
        q.display();
        System.out.println("Next transaction for review: " + q.dequeue());
        q.display();

        System.out.println("\nSTACK - REVERSE ADJUSTMENT");
        Stack st = new Stack();
        st.push(50);
        st.push(75);
        st.push(100);
        st.display();
        System.out.println("Reverse last adjustment amount: " + st.pop());
        st.display();
    }
}

/**
 * Task 4 OUTPUT
 *
 * QUEUE - MANUAL REVIEW
 * Queue: 101 102 103
 * Next transaction for review: 101
 * Queue: 102 103
 *
 * STACK - REVERSE ADJUSTMENT
 * Stack: 100 75 50
 * Reverse last adjustment amount: 100
 * Stack: 75 50
 *
 * Queue is FIFO; Stack is LIFO.
 * Enqueue, Dequeue, Push and Pop operations take O(1) time.
 */