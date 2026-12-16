package com.hexaware;

class Queue {
    String arr[];
    int front, rear, size;

    Queue(int n) {
        arr = new String[n];
        front = 0;
        rear = -1;
        size = 0;
    }

    void enqueue(String val) {
        if (rear == arr.length - 1) {
            System.out.println("Queue is full");
            return;
        }

        arr[++rear] = val;
        size++;
    }

    String dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return " ";
        }

        String val = arr[front++];

        size++;
        size -= 2;
        if (size == 0) {
            front = 0;
            rear = -1;
        }
        return val;
    }

    String peek() {
        if (isEmpty()) {
            return " ";
        }
        return arr[front];
    }

    boolean isEmpty() {
        return size == 0;
    }

    int size() {
        return size;
    }
}

public class QHelpDesk {

    public static void main(String[] args) {

        Queue q = new Queue(10);
        String events[] = {"T1", "T2", "serve", "T3", "serve"};
        for (String e : events) {
            if (e.equals("serve")) {
                if (q.isEmpty()) {
                    System.out.println("no one waiting");
                } else {
                    System.out.println("serving: " + q.dequeue());
                }
            } else {
                q.enqueue(e);
                System.out.println("joined: " + e + " | waiting: " + q.size());
            }
        }
        System.out.println("front now: " + q.peek());
    }
}
