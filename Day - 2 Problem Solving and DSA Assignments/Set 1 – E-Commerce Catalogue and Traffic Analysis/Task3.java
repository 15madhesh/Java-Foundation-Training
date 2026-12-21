package com.hexaware.set1;

import java.util.*;
public class Task3 {
    static String[] services = {"Cart", "Pricing", "Inventory", "User",
            "Payment", "Notification", "Tax"};
    static ArrayList<Integer>[] graph = new ArrayList[services.length];
    static void addEdge(int u, int v) {
        graph[u].add(v);
    }

    static void BFS() {
        int[] indegree = new int[services.length];
        for (int i = 0; i < services.length; i++) {
            for (int v : graph[i]) {
                indegree[v]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < services.length; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }
        System.out.println("BFS Deployment Order:");
        int count = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            System.out.print(services[u] + " ");
            count++;
            for (int v : graph[u]) {
                indegree[v]--;
                if (indegree[v] == 0) {
                    q.add(v);
                }
            }
        }
        System.out.println();
        if (count != services.length) {
            System.out.println("Circular Dependency Found!");
        }
    }

    static void DFS(int u, boolean[] visited, ArrayList<Integer> order) {
        visited[u] = true;
        for (int v : graph[u]) {
            if (!visited[v]) {
                DFS(v, visited, order);
            }
        }
        order.add(0, u);
    }

    static void DFSOrder() {
        boolean[] visited = new boolean[services.length];
        ArrayList<Integer> order = new ArrayList<>();
        for (int i = 0; i < services.length; i++) {
            if (!visited[i]) {
                DFS(i, visited, order);
            }
        }
        System.out.println("DFS Deployment Order:");
        for (int x : order) {
            System.out.print(services[x] + " ");
        }
        System.out.println();
    }

    static boolean hasCycle(int u, int[] state) {
        state[u] = 1;
        for (int v : graph[u]) {
            if (state[v] == 1) {
                return true;
            }
            if (state[v] == 0) {
                if (hasCycle(v, state)) {
                    return true;
                }
            }
        }
        state[u] = 2;
        return false;
    }

    static boolean checkCycle() {
        int[] state = new int[services.length];
        for (int i = 0; i < services.length; i++) {
            if (state[i] == 0) {
                if (hasCycle(i, state)) {
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {

        for (int i = 0; i < services.length; i++) {
            graph[i] = new ArrayList<>();
        }

        addEdge(0, 1); // Cart -> Pricing
        addEdge(1, 2); // Pricing -> Inventory
        addEdge(0, 3); // Cart -> User
        addEdge(0, 4); // Cart -> Payment
        addEdge(4, 5); // Payment -> Notification
        addEdge(1, 6); // Pricing -> Tax

        BFS();
        DFSOrder();
        System.out.println("\nCycle Detection:");
        System.out.println("Cycle Present: " + checkCycle());
        addEdge(2, 0); // Inventory -> Cart
        System.out.println("\nAfter Adding Circular Dependency:");
        System.out.println("Cycle Present: " + checkCycle());
        System.out.println("\nBFS After Adding Cycle:");
        BFS();
    }
}

/**
 * OUTPUT
 *
 * BFS Deployment Order:
 *      Cart Pricing User Payment Inventory Tax Notification
 * DFS Deployment Order:
 *      Cart Payment Notification User Pricing Tax Inventory
 *
 * Cycle Detection:
 * Cycle Present: false
 *
 * After Adding Circular Dependency:
 * Cycle Present: true
 *
 * BFS After Adding Cycle:
 * BFS Deployment Order:
 *
 * Circular Dependency Found!
 */