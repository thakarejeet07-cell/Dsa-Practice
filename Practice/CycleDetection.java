package Practice;

import java.util.*;

public class CycleDetection {

    // ---------- UNDIRECTED ----------
    static boolean hasCycleUndirected(List<List<Integer>> adj) {
        boolean[] visited = new boolean[adj.size()];
        for (int i = 0; i < adj.size(); i++) {
            if (!visited[i] && dfsU(adj, i, -1, visited)) return true;
        }
        return false;
    }

    static boolean dfsU(List<List<Integer>> adj, int u, int parent, boolean[] visited) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                if (dfsU(adj, v, u, visited)) return true;
            } else if (v != parent) {
                return true;                // visited and not the parent -> cycle
            }
        }
        return false;
    }

    // ---------- DIRECTED ----------
    static boolean hasCycleDirected(List<List<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        boolean[] onStack = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!visited[i] && dfsD(adj, i, visited, onStack)) return true;
        }
        return false;
    }

    static boolean dfsD(List<List<Integer>> adj, int u, boolean[] visited, boolean[] onStack) {
        visited[u] = true;
        onStack[u] = true;                  // u is in the current path
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                if (dfsD(adj, v, visited, onStack)) return true;
            } else if (onStack[v]) {
                return true;                // back edge -> cycle
            }
        }
        onStack[u] = false;                 // leaving u, so remove it from the path
        return false;
    }

    static List<List<Integer>> build(int n) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        return g;
    }

    public static void main(String[] args) {
        // Undirected: triangle 0-1-2 -> has cycle
        List<List<Integer>> g1 = build(3);
        g1.get(0).add(1); g1.get(1).add(0);
        g1.get(1).add(2); g1.get(2).add(1);
        g1.get(2).add(0); g1.get(0).add(2);
        System.out.println("Undirected triangle has cycle? " + hasCycleUndirected(g1));

        // Undirected: path 0-1-2 -> no cycle
        List<List<Integer>> g2 = build(3);
        g2.get(0).add(1); g2.get(1).add(0);
        g2.get(1).add(2); g2.get(2).add(1);
        System.out.println("Undirected path has cycle? " + hasCycleUndirected(g2));

        // Directed: 0->1->2->0 -> has cycle
        List<List<Integer>> g3 = build(3);
        g3.get(0).add(1);
        g3.get(1).add(2);
        g3.get(2).add(0);
        System.out.println("Directed 0->1->2->0 has cycle? " + hasCycleDirected(g3));

        // Directed: 0->1, 0->2, 1->2 -> no cycle (a DAG)
        List<List<Integer>> g4 = build(3);
        g4.get(0).add(1);
        g4.get(0).add(2);
        g4.get(1).add(2);
        System.out.println("Directed DAG has cycle? " + hasCycleDirected(g4));
    }
}
