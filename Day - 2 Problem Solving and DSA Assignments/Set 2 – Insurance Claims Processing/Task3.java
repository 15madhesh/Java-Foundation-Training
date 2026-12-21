package com.hexaware.set2;

import java.util.*;

public class Task3 {

    static String[] stages = {"Registration", "Assessment","Surveyor", "Settlement"};

    static ArrayList<Integer>[] graph = new ArrayList[stages.length];
    static void addEdge(int u, int v) {
        graph[u].add(v);
    }
  
    static void BFS(int start, int end) {
        boolean[] visited = new boolean[stages.length];
        int[] parent = new int[stages.length];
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
            System.out.println("No path found");
            return;
        }
        ArrayList<Integer> path = new ArrayList<>();
        int current = end;
        while (current != -1) {
            path.add(current);
            current = parent[current];
        }
        Collections.reverse(path);
        System.out.println("Shortest Approval Path:");
        for (int i = 0; i < path.size(); i++) {
            System.out.print(stages[path.get(i)]);
            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
        System.out.println("Number of stages: " + path.size());
    }

    static boolean DFS(int u, int[] state) {
        state[u] = 1;
        for (int v : graph[u]) {
            if (state[v] == 1) {
                return true;
            }
            if (state[v] == 0) {
                if (DFS(v, state)) {
                    return true;
                }
            }
        }
        state[u] = 2;
        return false;
    }

    static boolean checkCycle() {
        int[] state = new int[stages.length];
        for (int i = 0; i < stages.length; i++) {
            if (state[i] == 0) {
                if (DFS(i, state)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        for (int i = 0; i < stages.length; i++) {
            graph[i] = new ArrayList<>();
        }
        addEdge(0, 1); 
        addEdge(1, 2);
        addEdge(2, 3);
        addEdge(1, 3);
        System.out.println("Insurance Claim Approval");
        BFS(0, 3);
        System.out.println("\nCycle Detection:");
        System.out.println("Cycle Present: " + checkCycle());

        addEdge(3, 1);

        System.out.println("\nAfter Adding Circular Dependency:");
        System.out.println("Cycle Present: " + checkCycle());
    }
}


OUTPUT:

Insurance Claim Approval

Shortest Approval Path:
Registration -> Assessment -> Settlement
Number of stages: 3

Cycle Detection:
Cycle Present: false

After Adding Circular Dependency:
Cycle Present: true

BFS:
  Uses a Queue.
  Visits connected stages level by level.
  Finds the shortest path in an unweighted graph.
  
DFS:  
  Uses recursion.
  Visits connected stages deeply.
  Detects a cycle using three states:
    0 – Not visited.
    1 – Currently visiting.
    2 – Completely visited.
