package com.hexaware.set1;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

class Stack {
    private Order[] orders;
    private int top;
    private int size;

    public Stack(int size) {
        this.size = size;
        this.orders = new Order[size];
        this.top = -1;
    }

    public void push(Order order) {
        if (isFull()) {
            return;
        }
        orders[++top] = order;
    }

    public Order pop() {
        if (isEmpty()) {
            return null;
        }
        Order poppedOrder = orders[top];
        orders[top--] = null;
        return poppedOrder;
    }

    public Order peek() {
        if (isEmpty()) {
            return null;
        }
        return orders[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == size - 1;
    }
    public void saveState(Order order) {
        push(new Order(order));
    }
    public void undo(Order currentOrder) {
        if (isEmpty()) {
            return;
        }
        Order previousState = pop();
        currentOrder.setCustomerId(previousState.getCustomerId());
        currentOrder.setAmount(previousState.getAmount());
        currentOrder.setCreatedAt(previousState.getCreatedAt());
    }
}

class Queue {
    private Order[] orders;
    private int front;
    private int rear;
    private int capacity;
    private int size;

    public Queue(int capacity) {
        this.capacity = capacity;
        this.orders = new Order[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public void enqueue(Order order) {
        if (isFull()) {
            return;
        }
        rear = (rear + 1) % capacity;
        orders[rear] = order;
        size++;
    }
    public Order dequeue() {
        if (isEmpty()) {
            return null;
        }
        Order dispatched = orders[front];
        orders[front] = null;
        front = (front + 1) % capacity;
        size--;
        return dispatched;
    }

    public Order peek() {
        if (isEmpty()) {
            return null;
        }
        return orders[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
}

public class Task4 {
    public static void main(String[] args) {
        // Stack "undo last order edit"

        Stack stack = new Stack(5);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        Order order = new Order(103, 5001, 249.50, LocalDateTime.parse("2026-12-16 10:15", formatter));
        System.out.print("Original Order: ");
        order.display();
        stack.saveState(order);
        order.setAmount(519.80);
        System.out.println("After Edit 1 (Amount): ");
        order.display();
        stack.saveState(order);
        order.setCustomerId(1011);
        System.out.println("After Edit 2 (Customer ID): ");
        order.display();
        stack.undo(order);
        System.out.println("\nAfter Undo 1: ");
        order.display();
        stack.undo(order);
        System.out.println("After Undo 2: ");
        order.display();

        System.out.println("\nBuilt-in Stack Method : ");
        Deque<Order> undoStack = new ArrayDeque<>();
        System.out.println("Original Order: ");
        order.display();
        undoStack.push(new Order(order));
        order.setAmount(419.80);
        System.out.println("After Edit 1 (Amount): ");
        order.display();
        undoStack.push(new Order(order));
        order.setCustomerId(4010);
        System.out.println("After Edit 2 (Customer ID): ");
        order.display();
        if (!undoStack.isEmpty()) {
            Order prev = undoStack.pop();
            order.setCustomerId(prev.getCustomerId());
            order.setAmount(prev.getAmount());
            order.setCreatedAt(prev.getCreatedAt());
        }
        System.out.println("\nAfter Undo 1: ");
        order.display();

        //QUEUE "Dispatch Line"
        Queue queue = new Queue(5);
        List<Order> orders = new ArrayList<>();
        queue.enqueue(new Order(101, 5001, 249.50, LocalDateTime.parse("2026-12-16 10:15", formatter)));
        queue.enqueue(new Order(105, 5002, 89.99, LocalDateTime.parse("2026-12-16 11:05", formatter)));
        queue.enqueue(new Order(109, 5001, 450.00, LocalDateTime.parse("2026-12-16 12:30", formatter)));

        System.out.println("Next to dispatch (peek): ");
        queue.peek().display();
        System.out.println("Dispatched (dequeue): ");
        queue.dequeue().display();
        System.out.println("Dispatched (dequeue): ");
        queue.dequeue().display();

        System.out.println("\nBuilt-in Queue : ");
        Queue queue1 = new Queue(5);

        queue1.enqueue(new Order(101, 5001, 249.50, LocalDateTime.parse("2026-12-16 10:15", formatter)));
        queue1.enqueue(new Order(105, 5002, 89.99, LocalDateTime.parse("2026-12-16 11:05", formatter)));
        queue1.enqueue(new Order(109, 5001, 450.00, LocalDateTime.parse("2026-12-16 12:30", formatter)));

        System.out.println("Next to dispatch (peek): ");
        queue1.peek().display();
        System.out.println("Dispatched (poll): ");
        queue1.dequeue().display();
        System.out.println("Dispatched (dequeue): ");
        queue1.dequeue().display();
    }
}

/** Task 4 - OUTPUT
 * Original Order: Order Id : 103 Customer Id : 5001 Amount : 249.5 Created At : 2026-12-16T10:15
 * After Edit 1 (Amount):
 * Order Id : 103 Customer Id : 5001 Amount : 519.8 Created At : 2026-12-16T10:15
 * After Edit 2 (Customer ID):
 * Order Id : 103 Customer Id : 1011 Amount : 519.8 Created At : 2026-12-16T10:15
 *
 * After Undo 1:
 * Order Id : 103 Customer Id : 5001 Amount : 519.8 Created At : 2026-12-16T10:15
 * After Undo 2:
 * Order Id : 103 Customer Id : 5001 Amount : 249.5 Created At : 2026-12-16T10:15
 *
 * Built-in Stack Method :
 * Original Order:
 * Order Id : 103 Customer Id : 5001 Amount : 249.5 Created At : 2026-12-16T10:15
 * After Edit 1 (Amount):
 * Order Id : 103 Customer Id : 5001 Amount : 419.8 Created At : 2026-12-16T10:15
 * After Edit 2 (Customer ID):
 * Order Id : 103 Customer Id : 4010 Amount : 419.8 Created At : 2026-12-16T10:15
 *
 * After Undo 1:
 * Order Id : 103 Customer Id : 5001 Amount : 419.8 Created At : 2026-12-16T10:15
 * Next to dispatch (peek):
 * Order Id : 101 Customer Id : 5001 Amount : 249.5 Created At : 2026-12-16T10:15
 * Dispatched (dequeue):
 * Order Id : 101 Customer Id : 5001 Amount : 249.5 Created At : 2026-12-16T10:15
 * Dispatched (dequeue):
 * Order Id : 105 Customer Id : 5002 Amount : 89.99 Created At : 2026-12-16T11:05
 *
 * Built-in Queue :
 * Next to dispatch (peek):
 * Order Id : 101 Customer Id : 5001 Amount : 249.5 Created At : 2026-12-16T10:15
 * Dispatched (poll):
 * Order Id : 101 Customer Id : 5001 Amount : 249.5 Created At : 2026-12-16T10:15
 * Dispatched (dequeue):
 * Order Id : 105 Customer Id : 5002 Amount : 89.99 Created At : 2026-12-16T11:05
 */