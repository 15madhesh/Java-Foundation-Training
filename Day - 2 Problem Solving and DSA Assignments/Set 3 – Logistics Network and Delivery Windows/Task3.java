package com.hexaware.set3;

import java.util.*;

public class Task3 {

    static String[] hubs = { "H1", "H2", "H3", "H4", "H5", "H6", "H7", "H8", "H9", "H10" };
    static ArrayList<Integer>[] graph = new ArrayList[hubs.length];
    static void addEdge(int u, int v) {
        graph[u].add(v);
        graph[v].add(u);
    }
    static void BFS(int start, int end) {
        boolean[] visited = new boolean[hubs.length];
        int[] parent = new int[hubs.length];
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        visited[start] = true;
        while (!q.isEmpty()) {
            int u = q.poll();
            if (u == end) {
                break;
            }
            for (int v : graph[u]) {
                if (!visited[v]) {
                    visited[v] = true;
                    parent[v] = u;
                    q.add(v);
                }
            }
        }
        if (!visited[end]) {
            System.out.println("No route found");
            return;
        }
        ArrayList<Integer> path = new ArrayList<>();
        int current = end;
        while (current != -1) {
            path.add(current);
            current = parent[current];
        }

        Collections.reverse(path);
        System.out.println("Shortest Route:");

        for (int i = 0; i < path.size(); i++) {
            System.out.print(hubs[path.get(i)]);
            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
        System.out.println("Total Hops: " + (path.size() - 1));
    }

    static void DFS(int u, boolean[] visited) {
        visited[u] = true;
        System.out.print(hubs[u] + " ");
        for (int v : graph[u]) {
            if (!visited[v]) {
                DFS(v, visited);
            }
        }
    }

    public static void main(String[] args) {

        for (int i = 0; i < hubs.length; i++) {
            graph[i] = new ArrayList<>();
        }
        addEdge(0, 1); // H1 - H2
        addEdge(0, 2); // H1 - H3
        addEdge(1, 3); // H2 - H4
        addEdge(1, 4); // H2 - H5
        addEdge(2, 5); // H3 - H6
        addEdge(2, 6); // H3 - H7
        addEdge(3, 7); // H4 - H8
        addEdge(4, 7); // H5 - H8
        addEdge(5, 8); // H6 - H9
        addEdge(6, 9); // H7 - H10

        System.out.println("Courier Hub Network");
        System.out.println("\nShortest Route from H1 to H8:");
        BFS(0, 7);
        System.out.println("\n\nHubs Reachable from Central Depot H1:");
        boolean[] visited = new boolean[hubs.length];
        DFS(0, visited);
        System.out.println();
    }
}


OUTPUT:

Courier Hub Network

Shortest Route from H1 to H8:
H1 -> H2 -> H4 -> H8
Total Hops: 3

Hubs Reachable from Central Depot H1:
H1 H2 H4 H8 H5 H3 H6 H9 H7 H10

Adjacency List stores only the direct connections between hubs, instead of creating a full matrix of connections.
