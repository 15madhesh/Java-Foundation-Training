package com.hexaware.set3;

public class Task4 {
    static class Queue {
        int[] a = new int[10];
        int front = 0, rear = -1, size= 0;
        void enqueue(int id) {
            if (size == a.length) {
                return;
            }
            rear = (rear + 1) % a.length;
            a[rear] = id;
            size++;
        }
        int dequeue() {
            if (size == 0)
                return -1;
            int x = a[front];
            front = (front + 1) % a.length;
            size--;
            return x;
        }

        void display() {
            for (int i = 0; i < size; i++) {
                System.out.print(a[(front + i) % a.length] + " ");
            }
            System.out.println();
        }
    }

    static class Stack {
        int[] a = new int[10];
        int top = -1;

        void push(int id) {
            if (top == a.length - 1) {
                return;
            }
            a[++top] = id;
        }

        int pop() {
            if (top == -1)
                return -1;
            return a[top--];
        }

        void display() {
            for (int i = top; i >= 0; i--) {
                System.out.print(a[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Queue q = new Queue();
        q.enqueue(101);
        q.enqueue(102);
        q.enqueue(103);
        q.enqueue(104);
        System.out.println("Walk-in Patient Queue:");
        q.display();
        System.out.println("Serving Patient: " + q.dequeue());
        System.out.println("Queue After Serving:");
        q.display();

        Stack s = new Stack();

        s.push(101);
        s.push(102);
        s.push(103);
        s.push(104);
        System.out.println("\nRecently Viewed Patients:");
        s.display();
        System.out.println("Recently Viewed Patient: " + s.pop());
        System.out.println("Stack After Pop:");
        s.display();
    }
}

/**
 * Task 4 OUTPUT
 *
 * Walk-in Patient Queue:
 * 101 102 103 104
 * Serving Patient: 101
 * Queue After Serving:
 * 102 103 104
 *
 * Recently Viewed Patients:
 * 104 103 102 101
 * Recently Viewed Patient: 104
 * Stack After Pop:
 * 103 102 101
 *
 * Queue:
 *      Uses FIFO (First In First Out).
 *      enqueue() inserts a patient at the rear.
 *      dequeue() removes a patient from the front.
 *      Patient 101 is served first because they arrived first.
 * Stack:
 *      Uses LIFO (Last In First Out).
 *      push() adds a patient to the top.
 *      pop() removes the top patient.
 *      Patient 104 is retrieved first because they were viewed most recently.
 *
 * Both provide O(1) time complexity for insertion and deletion.
 */